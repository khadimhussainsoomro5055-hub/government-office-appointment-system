package pk.edu.sibau.governmentappointment.controller;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;

import static org.junit.jupiter.api.Assertions.*;

class ApiExceptionHandlerTest {
    private final ApiExceptionHandler handler = new ApiExceptionHandler();

    @Test
    void missingResourceReturnsNotFound() {
        ResponseEntity<?> response = handler.notFound();

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("The requested resource was not found",
                ((java.util.Map<?, ?>) response.getBody()).get("message"));
    }

    @Test
    void malformedJsonReturnsBadRequest() {
        ResponseEntity<?> response = handler.validation(
                new HttpMessageNotReadableException("Malformed JSON"));

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Invalid request body",
                ((java.util.Map<?, ?>) response.getBody()).get("message"));
    }

    @Test
    void wrongPasswordReturnsUnauthorizedWithGenericMessage() {
        ResponseEntity<?> response = handler.authenticationFailed(
                new BadCredentialsException("Bad credentials"));

        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
        assertEquals("Invalid email or password",
                ((java.util.Map<?, ?>) response.getBody()).get("message"));
    }

    @Test
    void deactivatedAccountReturnsSameGenericMessage() {
        ResponseEntity<?> response = handler.authenticationFailed(
                new DisabledException("User is disabled"));

        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
        assertEquals("Invalid email or password",
                ((java.util.Map<?, ?>) response.getBody()).get("message"));
    }
}
