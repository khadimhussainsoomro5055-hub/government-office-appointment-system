package pk.edu.sibau.governmentappointment;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import pk.edu.sibau.governmentappointment.model.AppointmentSlot;
import pk.edu.sibau.governmentappointment.model.AppointmentStatus;
import pk.edu.sibau.governmentappointment.model.GovernmentService;
import pk.edu.sibau.governmentappointment.model.Role;
import pk.edu.sibau.governmentappointment.model.User;
import pk.edu.sibau.governmentappointment.repository.AppointmentRepository;
import pk.edu.sibau.governmentappointment.repository.GovernmentServiceRepository;
import pk.edu.sibau.governmentappointment.repository.SlotRepository;
import pk.edu.sibau.governmentappointment.repository.UserRepository;
import pk.edu.sibau.governmentappointment.service.BookingService;

@SpringBootTest
public class ConcurrencyTest {

    @Autowired private BookingService bookingService;
    @Autowired private SlotRepository slots;
    @Autowired private UserRepository users;
    @Autowired private AppointmentRepository appointments;
    @Autowired private GovernmentServiceRepository services; 

    @Test
    void testConcurrentBooking_OnlyOneSeat() throws Exception {
        // 1. Save a service first (required by the FK)
        GovernmentService service = new GovernmentService();
        service.setActive(true);
        service.setName("Concurrency Test Service");
        service.setDescription("Test");
        service.setDurationMinutes(30);
        service = services.save(service);

        // 2. Create slot with capacity 1 and attach the service
        AppointmentSlot slot = new AppointmentSlot();
        slot.setActive(true);
        slot.setCapacity(1);
        slot.setAppointmentDate(LocalDate.now().plusDays(1));
        slot.setStartTime(LocalTime.of(10, 0));
        slot.setEndTime(LocalTime.of(10, 30));
        slot.setService(service); // <-- critical fix
        slot = slots.save(slot);

        // 3. Create 2 citizens
        User c1 = new User();
        c1.setEmail("c1@test.com"); c1.setFullName("C1"); c1.setPhone("123");
        c1.setPassword("pass"); c1.setRole(Role.CITIZEN);
        User c2 = new User();
        c2.setEmail("c2@test.com"); c2.setFullName("C2"); c2.setPhone("123");
        c2.setPassword("pass"); c2.setRole(Role.CITIZEN);
        c1 = users.save(c1);
        c2 = users.save(c2);

        // 4. Concurrent execution
        ExecutorService executor = Executors.newFixedThreadPool(2);
        CountDownLatch latch = new CountDownLatch(2);
        AtomicInteger successCount = new AtomicInteger(0);
        AppointmentSlot finalSlot = slot;
        User finalC1 = c1;
        User finalC2 = c2;

        Runnable task1 = () -> {
            try {
                latch.countDown(); latch.await();
                bookingService.book(finalSlot.getId(), finalC1);
                successCount.incrementAndGet();
            } catch (Exception ignored) {}
        };
        Runnable task2 = () -> {
            try {
                latch.countDown(); latch.await();
                bookingService.book(finalSlot.getId(), finalC2);
                successCount.incrementAndGet();
            } catch (Exception ignored) {}
        };

        executor.submit(task1);
        executor.submit(task2);
        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);

        // 5. Assertions
        assertEquals(1, successCount.get(), "Only one booking should succeed!");
        assertEquals(1,
            appointments.countBySlotIdAndStatusNot(slot.getId(), AppointmentStatus.CANCELLED),
            "Database should have exactly 1 appointment.");
    }
}