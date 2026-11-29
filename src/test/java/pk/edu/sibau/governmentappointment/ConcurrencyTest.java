package pk.edu.sibau.governmentappointment;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import pk.edu.sibau.governmentappointment.model.*;
import pk.edu.sibau.governmentappointment.repository.*;
import pk.edu.sibau.governmentappointment.service.BookingService;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class ConcurrencyTest {

    @Autowired private BookingService bookingService;
    @Autowired private SlotRepository slots;
    @Autowired private UserRepository users;
    @Autowired private AppointmentRepository appointments;

    @Test
    void testConcurrentBooking_OnlyOneSeat() throws Exception {
        // Setup: Create a slot with capacity 1
        AppointmentSlot slot = new AppointmentSlot();
        slot.setActive(true);
        slot.setCapacity(1);
        slot.setAppointmentDate(LocalDate.now().plusDays(1));
        slot.setStartTime(LocalTime.of(10, 0));
        slot.setEndTime(LocalTime.of(10, 30));
        
        GovernmentService service = new GovernmentService();
        service.setActive(true); service.setName("Test"); service.setDescription("Test"); service.setDurationMinutes(30);
        // Note: You'd need a ServiceRepository here to save it, but for brevity we assume it exists.
        // slot.setService(service);
        slot = slots.save(slot);

        // Setup: Create 2 citizens
        User c1 = new User();
         c1.setEmail("c1@test.com"); 
         c1.setFullName("C1");
         c1.setPhone("123"); 
         c1.setPassword("pass");
         c1.setRole(Role.CITIZEN);
        User c2 = new User(); 
        c2.setEmail("c2@test.com");
         c2.setFullName("C2"); 
         c2.setPhone("123"); 
         c2.setPassword("pass"); 
         c2.setRole(Role.CITIZEN);
        c1 = users.save(c1);
        c2 = users.save(c2);

        // Action: Concurrent Execution
        ExecutorService executor = Executors.newFixedThreadPool(2);
        CountDownLatch latch = new CountDownLatch(2);
        AtomicInteger successCount = new AtomicInteger(0);
        AppointmentSlot finalSlot = slot;
        final User finalC1 = c1;
        final User finalC2 = c2;

        Runnable task1 = () -> {
            try { latch.countDown(); latch.await(); bookingService.book(finalSlot.getId(), finalC1); successCount.incrementAndGet(); } catch (Exception e) {}
        };
        Runnable task2 = () -> {
            try { latch.countDown(); latch.await(); bookingService.book(finalSlot.getId(), finalC2); successCount.incrementAndGet(); } catch (Exception e) {}
        };

        executor.submit(task1);
        executor.submit(task2);
        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);

        // Assert: Only 1 should succeed
        assertEquals(1, successCount.get(), "Only one booking should succeed!");
        assertEquals(1, appointments.countBySlotIdAndStatusNot(slot.getId(), AppointmentStatus.CANCELLED), "Database should have exactly 1 appointment.");
    }
}