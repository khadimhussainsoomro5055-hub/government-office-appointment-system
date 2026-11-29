package pk.edu.sibau.governmentappointment.dto;

import jakarta.validation.constraints.NotNull;
import pk.edu.sibau.governmentappointment.model.AppointmentStatus;

public record AppointmentStatusRequest(
        @NotNull AppointmentStatus status
) {}
