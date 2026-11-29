package pk.edu.sibau.governmentappointment.dto;

import jakarta.validation.constraints.*;

public record RegistrationRequest(
        @NotBlank @Size(max = 120) String fullName,
        @NotBlank @Email @Size(max = 190) String email,
        @NotBlank @Size(max = 30) String phone,
        @NotBlank @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*[0-9]).{8,72}$") String password,
        @NotBlank String confirmPassword
) {}