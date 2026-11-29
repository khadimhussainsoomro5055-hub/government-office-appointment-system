package pk.edu.sibau.governmentappointment.dto;

import jakarta.validation.constraints.*;

public record ServiceRequest(
        @NotBlank @Size(max = 120) String name,
        @NotBlank @Size(max = 1000) String description,
        @NotNull @Min(5) @Max(480) Integer durationMinutes
) {}