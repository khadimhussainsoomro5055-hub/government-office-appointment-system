package pk.edu.sibau.governmentappointment.dto;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SlotRequestValidationTest {
    private static ValidatorFactory factory;
    private static Validator validator;

    private static final LocalDate DAY = LocalDate.now().plusDays(1);
    private static final LocalTime START = LocalTime.of(10, 0);
    private static final LocalTime END = LocalTime.of(10, 30);

    @BeforeAll
    static void setUp() {
        factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    static void tearDown() {
        factory.close();
    }

    private boolean isValid(SlotRequest request) {
        return validator.validate(request).isEmpty();
    }

    // ---- Capacity: boundary value analysis on @Min(1) @Max(500) ----

    @ParameterizedTest(name = "capacity {0} is accepted")
    @ValueSource(ints = {1, 2, 499, 500})
    void acceptsCapacityInsideTheBoundary(int capacity) {
        assertTrue(isValid(new SlotRequest(1L, DAY, START, END, capacity)));
    }

    @ParameterizedTest(name = "capacity {0} is rejected")
    @ValueSource(ints = {-1, 0, 501})
    void rejectsCapacityOutsideTheBoundary(int capacity) {
        assertFalse(isValid(new SlotRequest(1L, DAY, START, END, capacity)));
    }

    // ---- Required fields: each missing value must be rejected ----

    @Test
    void rejectsMissingCapacity() {
        assertFalse(isValid(new SlotRequest(1L, DAY, START, END, null)));
    }

    @Test
    void rejectsMissingServiceId() {
        assertFalse(isValid(new SlotRequest(null, DAY, START, END, 3)));
    }

    @Test
    void rejectsMissingDate() {
        assertFalse(isValid(new SlotRequest(1L, null, START, END, 3)));
    }

    @Test
    void rejectsMissingStartTime() {
        assertFalse(isValid(new SlotRequest(1L, DAY, null, END, 3)));
    }

    @Test
    void rejectsMissingEndTime() {
        assertFalse(isValid(new SlotRequest(1L, DAY, START, null, 3)));
    }
}