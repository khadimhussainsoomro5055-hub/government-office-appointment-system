package pk.edu.sibau.governmentappointment.dto;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RegistrationRequestValidationTest {
    private static ValidatorFactory factory;
    private static Validator validator;

    private static final String GOOD_EMAIL = "citizen.a@test.com";
    private static final String GOOD_PHONE = "03001234567";
    private static final String GOOD_PASSWORD = "Test@1234";

    @BeforeAll
    static void setUp() {
        factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    static void tearDown() {
        factory.close();
    }

    private RegistrationRequest request(String name, String email, String phone, String password) {
        return new RegistrationRequest(name, email, phone, password, GOOD_PASSWORD);
    }

    /** Names of the fields that failed validation (empty set = request is valid). */
    private Set<String> rejectedFields(RegistrationRequest request) {
        return validator.validate(request).stream()
                .map(violation -> violation.getPropertyPath().toString())
                .collect(Collectors.toSet());
    }

    @Test
    void acceptsAValidRegistration() {
        assertTrue(rejectedFields(request("Ali Khan", GOOD_EMAIL, GOOD_PHONE, GOOD_PASSWORD)).isEmpty());
    }

    // ---- Full name: boundary value analysis on @Size(max = 120) ----

    @Test
    void fullNameOf120CharactersIsAccepted() {
        assertTrue(rejectedFields(request("A".repeat(120), GOOD_EMAIL, GOOD_PHONE, GOOD_PASSWORD)).isEmpty());
    }

    @Test
    void fullNameOf121CharactersIsRejected() {
        assertEquals(Set.of("fullName"),
                rejectedFields(request("A".repeat(121), GOOD_EMAIL, GOOD_PHONE, GOOD_PASSWORD)));
    }

    @ParameterizedTest(name = "full name [{0}] is rejected")
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void missingFullNameIsRejected(String name) {
        assertEquals(Set.of("fullName"), rejectedFields(request(name, GOOD_EMAIL, GOOD_PHONE, GOOD_PASSWORD)));
    }

    // ---- Phone: boundary value analysis on @Size(max = 30) ----

    @Test
    void phoneOf30CharactersIsAccepted() {
        assertTrue(rejectedFields(request("Ali Khan", GOOD_EMAIL, "0".repeat(30), GOOD_PASSWORD)).isEmpty());
    }

    @Test
    void phoneOf31CharactersIsRejected() {
        assertEquals(Set.of("phone"),
                rejectedFields(request("Ali Khan", GOOD_EMAIL, "0".repeat(31), GOOD_PASSWORD)));
    }

    @ParameterizedTest(name = "phone [{0}] is rejected")
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void missingPhoneIsRejected(String phone) {
        assertEquals(Set.of("phone"), rejectedFields(request("Ali Khan", GOOD_EMAIL, phone, GOOD_PASSWORD)));
    }

    // ---- Email: equivalence partitions ----

    @ParameterizedTest(name = "email {0} is accepted")
    @ValueSource(strings = {"citizen.a@test.com", "admin@government.gov.pk"})
    void wellFormedEmailIsAccepted(String email) {
        assertTrue(rejectedFields(request("Ali Khan", email, GOOD_PHONE, GOOD_PASSWORD)).isEmpty());
    }

    @ParameterizedTest(name = "email {0} is rejected")
    @ValueSource(strings = {"citizen.a", "citizen.a.test.com", "citizen.a@", "@test.com", "citizen a@test.com"})
    void malformedEmailIsRejected(String email) {
        assertEquals(Set.of("email"), rejectedFields(request("Ali Khan", email, GOOD_PHONE, GOOD_PASSWORD)));
    }

    @ParameterizedTest(name = "email [{0}] is rejected")
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void missingEmailIsRejected(String email) {
        assertEquals(Set.of("email"), rejectedFields(request("Ali Khan", email, GOOD_PHONE, GOOD_PASSWORD)));
    }

    // ---- Password: equivalence partitions and length boundaries (8 to 72) ----

    @ParameterizedTest(name = "password {0} is accepted")
    @ValueSource(strings = {"Test@1234", "Password123", "Abcdefg1"})
    void validPasswordIsAccepted(String password) {
        assertTrue(rejectedFields(request("Ali Khan", GOOD_EMAIL, GOOD_PHONE, password)).isEmpty());
    }

    @ParameterizedTest(name = "password {0} is rejected")
    @ValueSource(strings = {"PasswordOnly", "1234567890"})
    void passwordWithoutBothLettersAndDigitsIsRejected(String password) {
        assertEquals(Set.of("password"), rejectedFields(request("Ali Khan", GOOD_EMAIL, GOOD_PHONE, password)));
    }

    @Test
    void passwordOf7CharactersIsRejected() {
        assertEquals(Set.of("password"),
                rejectedFields(request("Ali Khan", GOOD_EMAIL, GOOD_PHONE, "Abcdef1")));
    }

    @Test
    void passwordOf72CharactersIsAccepted() {
        assertTrue(rejectedFields(request("Ali Khan", GOOD_EMAIL, GOOD_PHONE, "Ab1" + "x".repeat(69))).isEmpty());
    }

    @Test
    void passwordOf73CharactersIsRejected() {
        assertEquals(Set.of("password"),
                rejectedFields(request("Ali Khan", GOOD_EMAIL, GOOD_PHONE, "Ab1" + "x".repeat(70))));
    }

    @Test
    void missingConfirmPasswordIsRejected() {
        RegistrationRequest request = new RegistrationRequest("Ali Khan", GOOD_EMAIL, GOOD_PHONE, GOOD_PASSWORD, "");
        assertEquals(Set.of("confirmPassword"), rejectedFields(request));
    }
}