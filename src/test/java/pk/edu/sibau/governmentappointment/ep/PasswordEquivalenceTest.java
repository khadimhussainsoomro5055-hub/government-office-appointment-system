package pk.edu.sibau.governmentappointment.ep;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import java.util.regex.Pattern;

public class PasswordEquivalenceTest {

    // Regex from RegistrationRequest DTO
    private static final Pattern PASSWORD_PATTERN = Pattern.compile("^(?=.*[A-Za-z])(?=.*[0-9]).{8,72}$");

    @Test
    void testValidPasswordClass() {
        // Equivalent Class 1: Valid (Has letters, numbers, 8+ chars)
        assertTrue(PASSWORD_PATTERN.matcher("Test@1234").matches());
        assertTrue(PASSWORD_PATTERN.matcher("Password123").matches());
    }

    @Test
    void testInvalidPasswordClass_NoNumbers() {
        // Equivalent Class 2: Invalid (No numbers)
        assertFalse(PASSWORD_PATTERN.matcher("PasswordOnly").matches());
    }

    @Test
    void testInvalidPasswordClass_NoLetters() {
        // Equivalent Class 3: Invalid (No letters)
        assertFalse(PASSWORD_PATTERN.matcher("1234567890").matches());
    }

    @Test
    void testInvalidPasswordClass_TooShort() {
        // Equivalent Class 4: Invalid (Less than 8 characters)
        assertFalse(PASSWORD_PATTERN.matcher("T3st@1").matches());
    }
}