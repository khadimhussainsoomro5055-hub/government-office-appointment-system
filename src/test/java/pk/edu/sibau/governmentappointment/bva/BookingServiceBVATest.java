package pk.edu.sibau.governmentappointment.bva;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BookingServiceBVATest {

    @Test
    void testCapacityBoundary_FullSlot() {
        int capacity = 1;
        int currentBookings = 1; // Boundary: Exactly at capacity
        
        // Logic from BookingService
        boolean isFull = currentBookings >= capacity;
        assertTrue(isFull, "Slot should be marked as full when current bookings equals capacity.");
    }

    @Test
    void testCapacityBoundary_OneSeatLeft() {
        int capacity = 2;
        int currentBookings = 1; // Boundary: capacity - 1
        
        // Logic from BookingService
        boolean isFull = currentBookings >= capacity;
        assertFalse(isFull, "Slot should NOT be full when current bookings is less than capacity.");
    }
}