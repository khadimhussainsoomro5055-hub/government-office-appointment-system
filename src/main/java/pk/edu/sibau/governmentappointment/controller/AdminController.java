package pk.edu.sibau.governmentappointment.controller;

import pk.edu.sibau.governmentappointment.config.OfficeHours;
import pk.edu.sibau.governmentappointment.dto.*;
import pk.edu.sibau.governmentappointment.model.*;
import pk.edu.sibau.governmentappointment.repository.*;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.time.Clock;
import java.util.*;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final GovernmentServiceRepository services;
    private final SlotRepository slots;
    private final UserRepository users;
    private final AppointmentRepository appointments;
    private final PasswordEncoder encoder;
    private final Clock clock;
    private final OfficeHours officeHours;

    public AdminController(GovernmentServiceRepository services,
                           SlotRepository slots,
                           UserRepository users,
                           AppointmentRepository appointments,
                           PasswordEncoder encoder,
                           Clock clock,
                           OfficeHours officeHours) {
        this.services = services;
        this.slots = slots;
        this.users = users;
        this.appointments = appointments;
        this.encoder = encoder;
        this.clock = clock;
        this.officeHours = officeHours;
    }

    // ---------- DASHBOARD ----------

    @GetMapping("/overview")
    public Map<String, Object> overview() {
        LocalDate d = LocalDate.now(clock);
        return Map.of(
                "activeServices", services.findByActiveTrueOrderByNameAsc().size(),
                "slotsToday", slots.findAll().stream()
                        .filter(s -> s.getAppointmentDate().equals(d) && s.isActive())
                        .count(),
                "bookingsToday", appointments.findByAppointmentDateOrderByAppointmentTimeAsc(d).size(),
                "staffAccounts", users.findByRole(Role.STAFF).size()
        );
    }

    // ---------- SERVICES ----------

    @GetMapping("/services")
    public List<GovernmentService> allServices() {
        return services.findAll();
    }

    @PostMapping("/services")
    public GovernmentService createService(@Valid @RequestBody ServiceRequest r) {
        GovernmentService s = new GovernmentService();
        s.setName(r.name().trim());
        s.setDescription(r.description().trim());
        s.setDurationMinutes(r.durationMinutes());
        return services.save(s);
    }

    @PutMapping("/services/{id}")
    public GovernmentService updateService(@PathVariable Long id, @Valid @RequestBody ServiceRequest r) {
        GovernmentService s = services.findById(id).orElseThrow();
        s.setName(r.name().trim());
        s.setDescription(r.description().trim());
        s.setDurationMinutes(r.durationMinutes());
        return services.save(s);
    }

    @PatchMapping("/services/{id}/deactivate")
    public Map<String, String> deactivateService(@PathVariable Long id) {
        GovernmentService s = services.findById(id).orElseThrow();
        s.setActive(false);
        services.save(s);
        return Map.of("message", "Service deactivated");
    }

    // ---------- SLOTS ----------

    @GetMapping("/slots")
    public Map<String, Object> allSlots(@RequestParam(defaultValue = "0") int page,
                                        @RequestParam(defaultValue = "10") int size) {
        if (page < 0 || size < 1) {
            throw new IllegalArgumentException("Page must be zero or greater and size must be positive");
        }
        Page<AppointmentSlot> result = slots.findAll(
                PageRequest.of(page, Math.min(size, 100),
                        Sort.by("appointmentDate").ascending()
                                .and(Sort.by("startTime").ascending())
                                .and(Sort.by("id").ascending()))
        );
        return pageView(result);
    }

    @PostMapping("/slots")
    public AppointmentSlot createSlot(@Valid @RequestBody SlotRequest r) {
        if (!r.appointmentDate().isAfter(LocalDate.now(clock))
                || !officeHours.contains(r.startTime(), r.endTime())) {
            throw new IllegalArgumentException("Select a future date and a time within office operating hours");
        }
        AppointmentSlot s = new AppointmentSlot();
        s.setService(services.findById(r.serviceId()).orElseThrow());
        s.setAppointmentDate(r.appointmentDate());
        s.setStartTime(r.startTime());
        s.setEndTime(r.endTime());
        s.setCapacity(r.capacity());
        return slots.save(s);
    }

    @PutMapping("/slots/{id}")
    public AppointmentSlot updateSlot(@PathVariable Long id, @Valid @RequestBody SlotRequest r) {
        AppointmentSlot s = slots.findById(id).orElseThrow();

        long historyCount = appointments.countBySlotId(id);

        if (historyCount > 0) {
            boolean detailsChanged =
                    !s.getService().getId().equals(r.serviceId())
                            || !s.getAppointmentDate().equals(r.appointmentDate())
                            || !s.getStartTime().equals(r.startTime())
                            || !s.getEndTime().equals(r.endTime());

            if (detailsChanged) {
                throw new IllegalArgumentException(
                        "Service, date, and time cannot be changed because this slot has appointment history"
                );
            }
        }

        long active = appointments.countBySlotIdAndStatusNot(id, AppointmentStatus.CANCELLED);
        if (r.capacity() < active) {
            throw new IllegalArgumentException("Capacity cannot be lower than active bookings");
        }
        if (!r.appointmentDate().isAfter(LocalDate.now(clock))
                || !officeHours.contains(r.startTime(), r.endTime())) {
            throw new IllegalArgumentException("Select a future date and a time within office operating hours");
        }
        s.setService(services.findById(r.serviceId()).orElseThrow());
        s.setAppointmentDate(r.appointmentDate());
        s.setStartTime(r.startTime());
        s.setEndTime(r.endTime());
        s.setCapacity(r.capacity());
        return slots.save(s);
    }

    @DeleteMapping("/slots/{id}")
    public Map<String, String> deleteSlot(@PathVariable Long id) {
        if (appointments.countBySlotId(id) > 0) {
            throw new IllegalArgumentException("A slot with appointment history cannot be deleted");
        }
        slots.deleteById(id);
        return Map.of("message", "Slot deleted");
    }

    // ---------- STAFF ----------

    @GetMapping("/staff")
    public Map<String, Object> staff(@RequestParam(defaultValue = "0") int page,
                                     @RequestParam(defaultValue = "10") int size) {
        if (page < 0 || size < 1) {
            throw new IllegalArgumentException("Page must be zero or greater and size must be positive");
        }
        Page<User> result = users.findByRole(
                Role.STAFF,
                PageRequest.of(page, Math.min(size, 100),
                        Sort.by("fullName").ascending().and(Sort.by("id").ascending()))
        );
        return Map.of(
                "content", result.getContent().stream()
                        .map(u -> Map.<String, Object>of(
                                "id", u.getId(),
                                "fullName", u.getFullName(),
                                "email", u.getEmail(),
                                "phone", u.getPhone(),
                                "active", u.isActive()))
                        .toList(),
                "page", result.getNumber(),
                "size", result.getSize(),
                "totalElements", result.getTotalElements(),
                "totalPages", result.getTotalPages()
        );
    }

    @PostMapping("/staff")
    public Map<String, Object> createStaff(@Valid @RequestBody StaffRequest r) {
        String email = r.email().trim().toLowerCase();
        if (users.existsByEmailIgnoreCase(email)) {
            throw new IllegalArgumentException("This email is already registered");
        }
        User u = new User();
        u.setFullName(r.fullName().trim());
        u.setEmail(email);
        u.setPhone(r.phone().trim());
        u.setPassword(encoder.encode(r.password()));
        u.setRole(Role.STAFF);
        u = users.save(u);
        return Map.of(
                "id", u.getId(),
                "fullName", u.getFullName(),
                "email", u.getEmail(),
                "active", u.isActive()
        );
    }

    @PatchMapping("/staff/{id}/active")
    public Map<String, String> staffActive(@PathVariable Long id,
                                           @RequestBody Map<String, Boolean> body) {
        User u = users.findById(id).orElseThrow();
        if (u.getRole() != Role.STAFF) {
            throw new IllegalArgumentException("Staff account not found");
        }
        u.setActive(Boolean.TRUE.equals(body.get("active")));
        users.save(u);
        return Map.of("message", "Staff account updated");
    }

    @PutMapping("/staff/{id}")
    public Map<String, Object> updateStaff(@PathVariable Long id, @Valid @RequestBody StaffRequest r) {
        User u = users.findById(id).orElseThrow();
        if (u.getRole() != Role.STAFF) {
            throw new IllegalArgumentException("Staff account not found");
        }
        String email = r.email().trim().toLowerCase();
        users.findByEmailIgnoreCase(email)
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new IllegalArgumentException("This email is already registered");
                });
        u.setFullName(r.fullName().trim());
        u.setEmail(email);
        u.setPhone(r.phone().trim());
        u.setPassword(encoder.encode(r.password()));
        u = users.save(u);
        return Map.of(
                "id", u.getId(),
                "fullName", u.getFullName(),
                "email", u.getEmail(),
                "active", u.isActive()
        );
    }

    // ---------- SUMMARY / REPORTS ----------

    @GetMapping("/summary")
    public Map<String, Long> summary(@RequestParam LocalDate from, @RequestParam LocalDate to) {
        if (to.isBefore(from)) {
            throw new IllegalArgumentException("End date must not be before start date");
        }
        return appointments.summaryRange(from, to, null).stream()
                .collect(Collectors.groupingBy(
                        a -> a.getStatus().name(),
                        Collectors.counting()));
    }

    @GetMapping(value = "/summary/export", produces = "text/csv")
    public ResponseEntity<byte[]> exportSummary(@RequestParam LocalDate from,
                                                @RequestParam LocalDate to) {
        if (to.isBefore(from)) {
            throw new IllegalArgumentException("End date must not be before start date");
        }
        Map<String, Long> totals = appointments.summaryRange(from, to, null).stream()
                .collect(Collectors.groupingBy(
                        a -> a.getStatus().name(),
                        Collectors.counting()));
        StringBuilder csv = new StringBuilder("from,to,status,count\r\n");
        for (AppointmentStatus status : AppointmentStatus.values()) {
            csv.append(from).append(',')
               .append(to).append(',')
               .append(status.name()).append(',')
               .append(totals.getOrDefault(status.name(), 0L))
               .append("\r\n");
        }
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=appointment-summary.csv")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(csv.toString().getBytes(StandardCharsets.UTF_8));
    }

    // ---------- HELPERS ----------

    private Map<String, Object> pageView(Page<?> page) {
        return Map.of(
                "content", page.getContent(),
                "page", page.getNumber(),
                "size", page.getSize(),
                "totalElements", page.getTotalElements(),
                "totalPages", page.getTotalPages()
        );
    }
}