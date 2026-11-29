package pk.edu.sibau.governmentappointment.service;

import pk.edu.sibau.governmentappointment.config.OfficeHours;
import pk.edu.sibau.governmentappointment.model.*;
import pk.edu.sibau.governmentappointment.repository.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest(properties = {
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.jpa.show-sql=false"
})
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Testcontainers(disabledWithoutDocker = true)
@Import({BookingService.class, OfficeHours.class, BookingConcurrencyMySqlIntegrationTest.TestClockConfiguration.class})
@Transactional(propagation = Propagation.NOT_SUPPORTED)
class BookingConcurrencyMySqlIntegrationTest {

    @Container
    static final MySQLContainer<?> MYSQL = new MySQLContainer<>("mysql:8.0")
            .withDatabaseName("appointment_test")
            .withUsername("test")
            .withPassword("test");

    @DynamicPropertySource
    static void databaseProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", MYSQL::getJdbcUrl);
        registry.add("spring.datasource.username", MYSQL::getUsername);
        registry.add("spring.datasource.password", MYSQL::getPassword);
        registry.add("spring.datasource.driver-class-name", MYSQL::getDriverClassName);
    }

    @Autowired private BookingService bookingService;
    @Autowired private UserRepository users;
    @Autowired private GovernmentServiceRepository services;
    @Autowired private SlotRepository slots;
    @Autowired private AppointmentRepository appointments;

    @Test
    void onlyOneOfTwoSimultaneousCitizensCanBookTheFinalPlace() throws Exception {
        User citizenA = saveCitizen("citizen.a@integration.test");
        User citizenB = saveCitizen("citizen.b@integration.test");

        GovernmentService service = new GovernmentService();
        service.setName("Concurrency Test Service");
        service.setDescription("Disposable integration-test service");
        service.setDurationMinutes(20);
        service = services.saveAndFlush(service);

        AppointmentSlot slot = new AppointmentSlot();
        slot.setService(service);
        slot.setAppointmentDate(LocalDate.now(testClock()).plusDays(1));
        slot.setStartTime(LocalTime.of(10, 0));
        slot.setEndTime(LocalTime.of(10, 20));
        slot.setCapacity(1);
        slot = slots.saveAndFlush(slot);

        Long slotId = slot.getId();
        Long citizenAId = citizenA.getId();
        Long citizenBId = citizenB.getId();

        CountDownLatch ready = new CountDownLatch(2);
        CountDownLatch start = new CountDownLatch(1);
        ExecutorService pool = Executors.newFixedThreadPool(2);
        try {
            Future<Boolean> first = pool.submit(() -> attemptBooking(slotId, citizenAId, ready, start));
            Future<Boolean> second = pool.submit(() -> attemptBooking(slotId, citizenBId, ready, start));

            ready.await();
            start.countDown();

            List<Boolean> outcomes = List.of(first.get(), second.get());
            assertEquals(1, outcomes.stream().filter(Boolean::booleanValue).count(),
                    "Exactly one concurrent request should reserve the final place");
            assertEquals(1L, appointments.countBySlotIdAndStatusNot(slotId, AppointmentStatus.CANCELLED),
                    "Persisted active bookings must not exceed capacity");
        } finally {
            pool.shutdownNow();
        }
    }

    private boolean attemptBooking(Long slotId, Long citizenId,
                                   CountDownLatch ready, CountDownLatch start) throws InterruptedException {
        ready.countDown();
        start.await();
        User citizen = users.findById(citizenId).orElseThrow();
        try {
            bookingService.book(slotId, citizen);
            return true;
        } catch (IllegalArgumentException expectedForFullSlot) {
            return false;
        }
    }

    private User saveCitizen(String email) {
        User citizen = new User();
        citizen.setFullName("Integration Citizen");
        citizen.setEmail(email);
        citizen.setPhone("03000000000");
        citizen.setPassword("test-only-hash");
        citizen.setRole(Role.CITIZEN);
        citizen.setActive(true);
        return users.saveAndFlush(citizen);
    }

    private static Clock testClock() {
        return Clock.fixed(Instant.parse("2026-11-29T12:00:00Z"), ZoneId.of("Asia/Karachi"));
    }

    @TestConfiguration
    static class TestClockConfiguration {
        @Bean
        Clock integrationTestClock() {
            return testClock();
        }
    }
}
