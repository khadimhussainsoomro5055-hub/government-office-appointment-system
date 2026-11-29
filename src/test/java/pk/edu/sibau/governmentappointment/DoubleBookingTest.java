package pk.edu.sibau.governmentappointment;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import pk.edu.sibau.governmentappointment.model.AppointmentSlot;
import pk.edu.sibau.governmentappointment.model.GovernmentService;
import pk.edu.sibau.governmentappointment.model.Role;
import pk.edu.sibau.governmentappointment.model.User;
import pk.edu.sibau.governmentappointment.repository.GovernmentServiceRepository;
import pk.edu.sibau.governmentappointment.repository.SlotRepository;
import pk.edu.sibau.governmentappointment.repository.UserRepository;
import pk.edu.sibau.governmentappointment.service.BookingService;

@SpringBootTest
@Transactional // Automatically rolls back the database after the test!
public class DoubleBookingTest {

    @Autowired private BookingService bookingService;
    @Autowired private SlotRepository slots;
    @Autowired private UserRepository users;
    @Autowired private GovernmentServiceRepository services;

    @Test
    void testSequentialDoubleBooking_ShouldRejectSecondCitizen() {
        // 1. Setup Service & Slot (Capacity 1)
        GovernmentService service = new GovernmentService();
        service.setActive(true);
        service.setName("Double Book Test Service");
        service.setDescription("Test");
        service.setDurationMinutes(30);
        service = services.save(service);

        AppointmentSlot slot = new AppointmentSlot();
        slot.setActive(true);
        slot.setCapacity(1); // Capacity is 1!
        slot.setAppointmentDate(LocalDate.now().plusDays(1));
        slot.setStartTime(LocalTime.of(11, 0));
        slot.setEndTime(LocalTime.of(11, 30));
        slot.setService(service);
        slot = slots.save(slot);

        // 2. Setup Citizen A and Citizen B
        long ts = System.currentTimeMillis();
        User citizenA = new User();
        citizenA.setEmail("a." + ts + "@test.com");
        citizenA.setFullName("Citizen A"); citizenA.setPhone("123"); citizenA.setPassword("pass");
        citizenA.setRole(Role.CITIZEN);
        citizenA = users.save(citizenA);

        User citizenB = new User();
        citizenB.setEmail("b." + ts + "@test.com");
        citizenB.setFullName("Citizen B"); citizenB.setPhone("456"); citizenB.setPassword("pass");
        citizenB.setRole(Role.CITIZEN);
        citizenB = users.save(citizenB);

        // 3. Citizen A books successfully
        final AppointmentSlot finalSlotA = slot;
        final User finalCitizenA = citizenA;
        assertDoesNotThrow(() -> {
            bookingService.book(finalSlotA.getId(), finalCitizenA);
        }, "Citizen A should be able to book the slot.");

        // 4. Citizen B tries to book the same slot and fails
        final AppointmentSlot finalSlotB = slot;
        final User finalCitizenB = citizenB;
        Exception exception = assertThrows(Exception.class, () -> {
            bookingService.book(finalSlotB.getId(), finalCitizenB);
        }, "Citizen B should NOT be able to book a full slot.");

        // Verify the error message (adjust this string to match your actual app error)
        String expectedMessage = "full"; // or "Capacity reached", "no available slots", etc.
        String actualMessage = exception.getMessage().toLowerCase();
        assertTrue(actualMessage.contains(expectedMessage), 
            "Expected error message to mention capacity or full, but got: " + exception.getMessage());
    }
}