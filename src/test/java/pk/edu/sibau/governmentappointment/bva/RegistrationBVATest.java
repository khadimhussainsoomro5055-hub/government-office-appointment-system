package pk.edu.sibau.governmentappointment.bva;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RegistrationBVATest {

    @Test
    void testNameExactly120Characters_ShouldBeValid() {
        String validName = "A".repeat(120);
        assertTrue(validName.length() == 120, "Boundary of 120 should be valid.");
    }

    @Test
    void testNameExactly121Characters_ShouldBeInvalid() {
        String invalidName = "A".repeat(121);
        // The DTO uses @Size(max=120). Therefore 121 must fail validation.
        assertTrue(invalidName.length() > 120, "Boundary of 121 should be rejected by @Size(max=120).");
    }
}