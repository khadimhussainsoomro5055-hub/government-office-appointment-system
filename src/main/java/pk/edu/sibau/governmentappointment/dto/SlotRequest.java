package pk.edu.sibau.governmentappointment.dto;

import jakarta.validation.constraints.*;
import java.time.*;

public record SlotRequest(
        @NotNull Long serviceId,
        @NotNull LocalDate appointmentDate,
        @NotNull LocalTime startTime,
        @NotNull LocalTime endTime,
        @NotNull @Min(1) @Max(500) Integer capacity
) {}