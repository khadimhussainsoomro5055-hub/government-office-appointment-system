package pk.edu.sibau.governmentappointment.bva;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AdminServiceBVATest {

    // Logic matches @Min(5) and @Max(480) on ServiceRequest DTO
    private boolean isValidDuration(int duration) {
        return duration >= 5 && duration <= 480;
    }

    @Test
    void testDurationBoundaries() {
        // Valid boundaries
        assertTrue(isValidDuration(5), "5 mins is the minimum valid duration.");
        assertTrue(isValidDuration(480), "480 mins is the maximum valid duration.");
        
        // Invalid boundaries
        assertFalse(isValidDuration(4), "4 mins should be rejected (below minimum).");
        assertFalse(isValidDuration(0), "0 mins should be rejected.");
        assertFalse(isValidDuration(-5), "-5 mins should be rejected.");
    }
}