package pk.edu.sibau.governmentappointment.bva;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SlotCapacityBVATest {

    // Logic matches @Min(1) and @Max(500) on SlotRequest DTO
    private boolean isValidCapacity(int capacity) {
        return capacity >= 1 && capacity <= 500;
    }

    @Test
    void testCapacityBoundaries() {
        // Valid boundaries
        assertTrue(isValidCapacity(1), "Capacity of 1 is valid.");
        
        // Invalid boundaries
        assertFalse(isValidCapacity(0), "Capacity of 0 should be rejected.");
        assertFalse(isValidCapacity(-1), "Capacity of -1 should be rejected.");
    }
}