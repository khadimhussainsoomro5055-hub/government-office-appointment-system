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

import pk.edu.sibau.governmentappointment.model.Appointment;
import pk.edu.sibau.governmentappointment.model.AppointmentSlot;
import pk.edu.sibau.governmentappointment.model.AppointmentStatus;
import pk.edu.sibau.governmentappointment.model.GovernmentService;
import pk.edu.sibau.governmentappointment.model.Role;
import pk.edu.sibau.governmentappointment.model.User;
import pk.edu.sibau.governmentappointment.repository.AppointmentRepository;
import pk.edu.sibau.governmentappointment.repository.GovernmentServiceRepository;
import pk.edu.sibau.governmentappointment.repository.HistoryRepository;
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
    @Autowired private HistoryRepository history; 

    @Test
    void testConcurrentBooking_OnlyOneSeat() throws Exception {
        // Variables declared outside try so the finally block can access them
        GovernmentService service = null;
        AppointmentSlot slot = null;
        User c1 = null;
        User c2 = null;

        try {
            // 1. Save a service first (required by the FK)
            service = new GovernmentService();
            service.setActive(true);
            service.setName("Concurrency Test Service");
            service.setDescription("Test");
            service.setDurationMinutes(30);
            service = services.save(service);

            // 2. Create slot with capacity 1 and attach the service
            slot = new AppointmentSlot();
            slot.setActive(true);
            slot.setCapacity(1);
            slot.setAppointmentDate(LocalDate.now().plusDays(1));
            slot.setStartTime(LocalTime.of(10, 0));
            slot.setEndTime(LocalTime.of(10, 30));
            slot.setService(service);
            slot = slots.save(slot);

            // 3. Create 2 citizens with unique emails to avoid duplicate entry errors
            long ts = System.currentTimeMillis();

            c1 = new User();
            c1.setEmail("c1." + ts + "@test.com");
            c1.setFullName("C1"); c1.setPhone("123"); c1.setPassword("pass");
            c1.setRole(Role.CITIZEN);

            c2 = new User();
            c2.setEmail("c2." + ts + "@test.com");
            c2.setFullName("C2"); c2.setPhone("123"); c2.setPassword("pass");
            c2.setRole(Role.CITIZEN);

            c1 = users.save(c1);
            c2 = users.save(c2);

            // 4. Concurrent execution
            ExecutorService executor = Executors.newFixedThreadPool(2);
            CountDownLatch latch = new CountDownLatch(2);
            AtomicInteger successCount = new AtomicInteger(0);
            
            // Need effectively final variables for use inside lambdas
            final AppointmentSlot finalSlot = slot;
            final User finalC1 = c1;
            final User finalC2 = c2;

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

        } finally {
            // 6. CLEANUP: Remove all test data from the real MySQL database
            // We do this in a 'finally' block so data is deleted even if the test fails.
            try {
                if (slot != null) {
                    // First delete any appointments created for this slot
                    java.util.List<Appointment> slotAppointments = new java.util.ArrayList<>();
                    for (Appointment appointment : appointments.findAll()) {
                        if (appointment.getSlot() != null && appointment.getSlot().getId().equals(slot.getId())) {
                            slotAppointments.add(appointment);
                        }
                    }
                    if (!slotAppointments.isEmpty()) {
                        history.deleteByAppointment_IdIn(
                                slotAppointments.stream().map(Appointment::getId).toList());
                        appointments.deleteAll(slotAppointments);
                    }
                }
                if (c1 != null) users.delete(c1);
                if (c2 != null) users.delete(c2);
                if (slot != null) slots.delete(slot);
                if (service != null) services.delete(service);
            } catch (Exception e) {
                System.err.println("Cleanup failed: " + e.getMessage());
            }
        }
    }
}