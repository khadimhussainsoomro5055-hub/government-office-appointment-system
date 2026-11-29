package pk.edu.sibau.governmentappointment.dto;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ServiceRequestValidationTest {
    private static ValidatorFactory factory;
    private static Validator validator;

    @BeforeAll
    static void setUp() {
        factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    static void tearDown() {
        factory.close();
    }

    private boolean isValid(Integer minutes) {
        return validator.validate(
                new ServiceRequest("Passport Renewal", "Renew a passport", minutes)).isEmpty();
    }

    @ParameterizedTest(name = "duration {0} is accepted")
    @ValueSource(ints = {5, 6, 479, 480})
    void acceptsDurationsInsideTheBoundary(int minutes) {
        assertTrue(isValid(minutes));
    }

    @ParameterizedTest(name = "duration {0} is rejected")
    @ValueSource(ints = {-5, 0, 4, 481})
    void rejectsDurationsOutsideTheBoundary(int minutes) {
        assertFalse(isValid(minutes));
    }

    @Test
    void rejectsMissingDuration() {
        assertFalse(isValid(null));
    }
}