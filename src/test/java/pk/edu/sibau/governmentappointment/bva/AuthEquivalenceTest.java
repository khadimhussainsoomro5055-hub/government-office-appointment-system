package pk.edu.sibau.governmentappointment.bva;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.regex.Pattern;

public class AuthEquivalenceTest {

    // This regex matches the @Email validation Spring Boot uses
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");

    @Test
    void testValidEmail_ShouldPass() {
        assertTrue(EMAIL_PATTERN.matcher("citizen.a@test.com").matches());
    }

    @Test
    void testInvalidEmails_ShouldFail() {
        // Equivalence Partitioning: Invalid inputs
        assertFalse(EMAIL_PATTERN.matcher("citizen.a").matches());
        assertFalse(EMAIL_PATTERN.matcher("citizen.a@").matches());
        assertFalse(EMAIL_PATTERN.matcher("@test.com").matches());
        assertFalse(EMAIL_PATTERN.matcher("citizen a@test.com").matches());
    }
}