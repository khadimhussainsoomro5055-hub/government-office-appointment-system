package pk.edu.sibau.governmentappointment.controller;

import pk.edu.sibau.governmentappointment.model.*;
import pk.edu.sibau.governmentappointment.repository.*;
import pk.edu.sibau.governmentappointment.service.BookingService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.time.Clock;
import java.util.*;
import org.springframework.data.domain.*;

@RestController
@RequestMapping("/api/staff")
public class StaffController {

    private final UserRepository users;
    private final AppointmentRepository appointments;
    private final BookingService booking;
    private final Clock clock;

    public StaffController(UserRepository users,
                           AppointmentRepository appointments,
                           BookingService booking,
                           Clock clock) {
        this.users = users;
        this.appointments = appointments;
        this.booking = booking;
        this.clock = clock;
    }

    private User current(Authentication a) {
        return users.findByEmailIgnoreCase(a.getName()).orElseThrow();
    }

    // ---------- QUEUE ----------

    @GetMapping("/appointments")
    public Map<String, Object> queue(@RequestParam(required = false) String search,
                                     @RequestParam(required = false) AppointmentStatus status,
                                     @RequestParam(defaultValue = "0") int page,
                                     @RequestParam(defaultValue = "10") int size) {
        return pageView(
                search == null || search.isBlank() ? null : search.trim(),
                status, page, size);
    }

    @GetMapping("/search")
    public Map<String, Object> search(@RequestParam String q,
                                      @RequestParam(required = false) AppointmentStatus status,
                                      @RequestParam(defaultValue = "0") int page,
                                      @RequestParam(defaultValue = "10") int size) {
        return pageView(q.trim(), status, page, size);
    }

    private Map<String, Object> pageView(String term, AppointmentStatus status, int page, int size) {
        if (page < 0 || size < 1) {
            throw new IllegalArgumentException("Page must be zero or greater and size must be positive");
        }
        Page<Appointment> result = appointments.searchQueue(
                LocalDate.now(clock),
                term,
                status,
                PageRequest.of(page, Math.min(size, 100),
                        Sort.by("appointmentTime").ascending()
                                .and(Sort.by("id").ascending()))
        );
        return Map.of(
                "content", result.getContent().stream().map(this::view).toList(),
                "page", result.getNumber(),
                "size", result.getSize(),
                "totalElements", result.getTotalElements(),
                "totalPages", result.getTotalPages()
        );
    }

    // ---------- STATUS TRANSITION ----------

    @PostMapping("/appointments/{id}/status")
    public Map<String, Object> status(@PathVariable Long id,
                                      @RequestBody Map<String, String> body,
                                      Authentication auth) {
        return view(booking.changeStatus(
                id,
                AppointmentStatus.valueOf(body.get("status")),
                current(auth)));
    }

    // ---------- SAFE PROJECTION ----------

    private Map<String, Object> view(Appointment a) {
        return Map.of(
                "id", a.getId(),
                "referenceNumber", a.getReferenceNumber(),
                "citizen", a.getCitizen().getFullName(),
                "service", a.getSlot().getService().getName(),
                "date", a.getAppointmentDate(),
                "time", a.getAppointmentTime(),
                "status", a.getStatus().name()
        );
    }
}