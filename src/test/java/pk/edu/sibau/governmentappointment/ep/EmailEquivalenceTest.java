package pk.edu.sibau.governmentappointment.ep;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.regex.Pattern;

import org.junit.jupiter.api.Test;

public class EmailEquivalenceTest {

    // Spring Boot's @Email validation roughly follows this standard
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");

    @Test
    void testValidEmailClass() {
        // Equivalent Class 1: Valid Emails
        assertTrue(EMAIL_PATTERN.matcher("citizen.a@test.com").matches());
        assertTrue(EMAIL_PATTERN.matcher("admin@government.gov.pk").matches());
    }

    @Test
    void testInvalidEmailClass_MissingAtSymbol() {
        // Equivalent Class 2: Invalid Emails (No @)
        assertFalse(EMAIL_PATTERN.matcher("citizen.a").matches());
        assertFalse(EMAIL_PATTERN.matcher("citizen.a.test.com").matches());
    }

    @Test
    void testInvalidEmailClass_MissingDomain() {
        // Equivalent Class 3: Invalid Emails (No domain)
        assertFalse(EMAIL_PATTERN.matcher("citizen.a@").matches());
        assertFalse(EMAIL_PATTERN.matcher("@test.com").matches());
    }
}