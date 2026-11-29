package pk.edu.sibau.governmentappointment.ep;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import pk.edu.sibau.governmentappointment.model.AppointmentStatus;

public class AppointmentStatusEquivalenceTest {

    // Mimics the logic in BookingService.changeStatus
    private boolean isValidTransition(AppointmentStatus current, AppointmentStatus next) {
        return (current == AppointmentStatus.BOOKED && next == AppointmentStatus.ARRIVED) ||
               (current == AppointmentStatus.ARRIVED && next == AppointmentStatus.IN_SERVICE) ||
               (current == AppointmentStatus.IN_SERVICE && (next == AppointmentStatus.COMPLETED || next == AppointmentStatus.CANCELLED));
    }

    @Test
    void testValidTransitionClass() {
        // Equivalent Class 1: Valid Transitions
        assertTrue(isValidTransition(AppointmentStatus.BOOKED, AppointmentStatus.ARRIVED));
        assertTrue(isValidTransition(AppointmentStatus.ARRIVED, AppointmentStatus.IN_SERVICE));
        assertTrue(isValidTransition(AppointmentStatus.IN_SERVICE, AppointmentStatus.COMPLETED));
    }

    @Test
    void testInvalidTransitionClass_SkippingSteps() {
        // Equivalent Class 2: Invalid (Skipping steps)
        assertFalse(isValidTransition(AppointmentStatus.BOOKED, AppointmentStatus.COMPLETED));
        assertFalse(isValidTransition(AppointmentStatus.BOOKED, AppointmentStatus.IN_SERVICE));
    }

    @Test
    void testInvalidTransitionClass_GoingBackwards() {
        // Equivalent Class 3: Invalid (Going backwards)
        assertFalse(isValidTransition(AppointmentStatus.COMPLETED, AppointmentStatus.ARRIVED));
        assertFalse(isValidTransition(AppointmentStatus.ARRIVED, AppointmentStatus.BOOKED));
    }
}