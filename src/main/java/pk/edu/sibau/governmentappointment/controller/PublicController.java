package pk.edu.sibau.governmentappointment.controller;

import pk.edu.sibau.governmentappointment.config.OfficeHours;
import pk.edu.sibau.governmentappointment.model.*;
import pk.edu.sibau.governmentappointment.repository.*;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.time.Clock;
import java.util.*;

@RestController
@RequestMapping("/api")
public class PublicController {

    private final GovernmentServiceRepository services;
    private final SlotRepository slots;
    private final AppointmentRepository appointments;
    private final Clock clock;
    private final OfficeHours officeHours;

    public PublicController(GovernmentServiceRepository services,
                            SlotRepository slots,
                            AppointmentRepository appointments,
                            Clock clock,
                            OfficeHours officeHours) {
        this.services = services;
        this.slots = slots;
        this.appointments = appointments;
        this.clock = clock;
        this.officeHours = officeHours;
    }

    // ---------- BROWSE SERVICES ----------

    @GetMapping("/services")
    public List<Map<String, Object>> services() {
        return services.findByActiveTrueOrderByNameAsc().stream()
                .map(s -> Map.<String, Object>of(
                        "id", s.getId(),
                        "name", s.getName(),
                        "description", s.getDescription(),
                        "durationMinutes", s.getDurationMinutes()))
                .toList();
    }

    // ---------- BROWSE AVAILABLE SLOTS ----------

    @GetMapping("/services/{id}/slots")
    public List<Map<String, Object>> slots(@PathVariable Long id) {
        return slots.findByServiceIdAndActiveTrueAndAppointmentDateGreaterThanEqualOrderByAppointmentDateAscStartTimeAsc(
                        id, LocalDate.now(clock).plusDays(1))
                .stream()
                .filter(s -> officeHours.contains(s.getStartTime(), s.getEndTime()))
                .map(s -> {
                    long count = appointments.countBySlotIdAndStatusNot(s.getId(), AppointmentStatus.CANCELLED);
                    return Map.<String, Object>of(
                            "id", s.getId(),
                            "date", s.getAppointmentDate(),
                            "startTime", s.getStartTime(),
                            "endTime", s.getEndTime(),
                            "capacity", s.getCapacity(),
                            "booked", count,
                            "available", Math.max(0, s.getCapacity() - count));
                })
                .filter(s -> ((Number) s.get("available")).longValue() > 0)
                .toList();
    }
}