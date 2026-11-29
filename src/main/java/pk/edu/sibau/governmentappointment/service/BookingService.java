package pk.edu.sibau.governmentappointment.service;

import pk.edu.sibau.governmentappointment.config.OfficeHours;
import pk.edu.sibau.governmentappointment.model.*;
import pk.edu.sibau.governmentappointment.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.*;
import java.security.SecureRandom;

@Service
public class BookingService {

    private final SlotRepository slots;
    private final AppointmentRepository appointments;
    private final HistoryRepository history;
    private final Clock clock;
    private final OfficeHours officeHours;
    private final SecureRandom random = new SecureRandom();

    public BookingService(SlotRepository slots,
                          AppointmentRepository appointments,
                          HistoryRepository history,
                          Clock clock,
                          OfficeHours officeHours) {
        this.slots = slots;
        this.appointments = appointments;
        this.history = history;
        this.clock = clock;
        this.officeHours = officeHours;
    }

    // ==================== BOOK ====================

    @Transactional
    public Appointment book(Long slotId, User citizen) {
        AppointmentSlot slot = slots.findLockedById(slotId)
                .orElseThrow(() -> new IllegalArgumentException("Appointment slot not found"));

        if (!slot.isActive() || !slot.getService().isActive()) {
            throw new IllegalArgumentException("Slot is unavailable");
        }
        if (!officeHours.contains(slot.getStartTime(), slot.getEndTime())) {
            throw new IllegalArgumentException("The selected slot is outside office operating hours");
        }
        if (!slot.getAppointmentDate().isAfter(LocalDate.now(clock))) {
            throw new IllegalArgumentException("Only future appointment dates can be booked");
        }
        if (appointments.existsBySlotIdAndCitizenIdAndStatusNot(
                slotId, citizen.getId(), AppointmentStatus.CANCELLED)) {
            throw new IllegalArgumentException("You already have an active appointment for this slot");
        }
        if (appointments.countBySlotIdAndStatusNot(slotId, AppointmentStatus.CANCELLED)
                >= slot.getCapacity()) {
            throw new IllegalArgumentException("Slot is full/unavailable");
        }

        Appointment a = new Appointment();
        a.setCitizen(citizen);
        a.setSlot(slot);
        a.setAppointmentDate(slot.getAppointmentDate());
        a.setAppointmentTime(slot.getStartTime());
        a.setCreatedAt(LocalDateTime.now(clock));
        a.setLastStatusChangeAt(LocalDateTime.now(clock));
        a.setReferenceNumber(reference());
        a.setStatus(AppointmentStatus.BOOKED);

        Appointment saved = appointments.save(a);
        record(saved, null, AppointmentStatus.BOOKED, citizen);
        return saved;
    }

    // ==================== CANCEL (citizen-initiated) ====================

    @Transactional
    public void cancel(Long id, User citizen) {
        Appointment a = appointments.findByIdAndCitizenId(id, citizen.getId())
                .orElseThrow(() -> new IllegalArgumentException("Appointment not found"));

        if (a.getStatus() != AppointmentStatus.BOOKED
                || !a.getAppointmentDate().isAfter(LocalDate.now(clock))) {
            throw new IllegalArgumentException("This appointment cannot be cancelled");
        }
        change(a, AppointmentStatus.CANCELLED, citizen);
    }

    // ==================== STATUS TRANSITION (staff/admin-initiated) ====================

    @Transactional
    public Appointment changeStatus(Long id, AppointmentStatus next, User actor) {
        Appointment a = appointments.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Appointment not found"));

        boolean valid =
                (a.getStatus() == AppointmentStatus.BOOKED && next == AppointmentStatus.ARRIVED)
             || (a.getStatus() == AppointmentStatus.ARRIVED && next == AppointmentStatus.IN_SERVICE)
             || (a.getStatus() == AppointmentStatus.IN_SERVICE
                    && (next == AppointmentStatus.COMPLETED || next == AppointmentStatus.CANCELLED));

        if (!valid) {
            throw new IllegalArgumentException("Invalid appointment status transition");
        }
        change(a, next, actor);
        return a;
    }

    // ==================== INTERNAL HELPERS ====================

    private void change(Appointment a, AppointmentStatus next, User actor) {
        AppointmentStatus old = a.getStatus();
        a.setStatus(next);
        a.setLastStatusChangeAt(LocalDateTime.now(clock));
        appointments.save(a);
        record(a, old, next, actor);
    }

    private void record(Appointment a, AppointmentStatus old, AppointmentStatus next, User actor) {
        AppointmentStatusHistory h = new AppointmentStatusHistory();
        h.setAppointment(a);
        h.setOldStatus(old);
        h.setNewStatus(next);
        h.setActor(actor);
        h.setChangedAt(LocalDateTime.now(clock));
        history.save(h);
    }

    private String reference() {
        String chars = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
        StringBuilder s = new StringBuilder("APT-").append(Year.now(clock).getValue());
        for (int i = 0; i < 8; i++) {
            s.append(chars.charAt(random.nextInt(chars.length())));
        }
        return s.toString();
    }
}