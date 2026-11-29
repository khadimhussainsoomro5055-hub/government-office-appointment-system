package pk.edu.sibau.governmentappointment.controller;

import pk.edu.sibau.governmentappointment.config.OfficeHours;
import pk.edu.sibau.governmentappointment.dto.SlotRequest;
import pk.edu.sibau.governmentappointment.model.*;
import pk.edu.sibau.governmentappointment.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.Authentication;

import java.time.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AdminControllerSlotHistoryTest {

    @Mock private GovernmentServiceRepository services;
    @Mock private SlotRepository slots;
    @Mock private UserRepository users;
    @Mock private AppointmentRepository appointments;
    @Mock private PasswordEncoder encoder;
    @Mock private AdminAuditLogRepository auditLogs;

    private AdminController controller;
    private AppointmentSlot slot;
    private GovernmentService service;

    private final Clock clock = Clock.fixed(
            Instant.parse("2026-11-29T12:00:00Z"),
            ZoneId.of("Asia/Karachi"));

    @BeforeEach
    void setUp() {
        controller = new AdminController(
                services, slots, users, appointments, encoder,
                clock, new OfficeHours("09:00", "17:00"), auditLogs);

        service = new GovernmentService();
        service.setId(1L);
        service.setName("Identity Service");

        slot = new AppointmentSlot();
        slot.setId(10L);
        slot.setService(service);
        slot.setAppointmentDate(LocalDate.now(clock).plusDays(2));
        slot.setStartTime(LocalTime.of(10, 0));
        slot.setEndTime(LocalTime.of(10, 30));
        slot.setCapacity(5);

        when(slots.findById(10L)).thenReturn(java.util.Optional.of(slot));
    }

    private Authentication adminAuthentication() {
        return new UsernamePasswordAuthenticationToken(
                "admin@test.com", "", java.util.List.of(new SimpleGrantedAuthority("ROLE_ADMIN")));
    }

    @Test
    void rejectsScheduleChangeWhenSlotHasAnyAppointmentHistory() {
        when(appointments.countBySlotId(10L)).thenReturn(1L);

        SlotRequest changedSchedule = new SlotRequest(
                1L,
                slot.getAppointmentDate().plusDays(1),
                slot.getStartTime(),
                slot.getEndTime(),
                5);

        IllegalArgumentException error = assertThrows(
                IllegalArgumentException.class,
                () -> controller.updateSlot(10L, changedSchedule, adminAuthentication()));

        assertTrue(error.getMessage().contains("appointment history"));
        assertEquals(LocalDate.now(clock).plusDays(2), slot.getAppointmentDate());
        verify(slots, never()).save(any());
    }

    @Test
    void allowsCapacityOnlyChangeWhenSlotHasAppointmentHistory() {
        when(appointments.countBySlotId(10L)).thenReturn(1L);
        when(appointments.countBySlotIdAndStatusNot(10L, AppointmentStatus.CANCELLED))
                .thenReturn(1L);
        when(services.findById(1L)).thenReturn(java.util.Optional.of(service));
        when(slots.save(slot)).thenReturn(slot);

        SlotRequest capacityOnly = new SlotRequest(
                1L, slot.getAppointmentDate(), slot.getStartTime(),
                slot.getEndTime(), 6);

        AppointmentSlot updated = controller.updateSlot(10L, capacityOnly, () -> "admin@test.com");

        assertEquals(6, updated.getCapacity());
        verify(slots).save(slot);
        verify(auditLogs).save(argThat(log -> log.getAction().equals("UPDATE")
                && log.getEntityType().equals("SLOT")
                && log.getActorEmail().equals("admin@test.com")));
    }

    @Test
    void rejectsCapacityBelowActiveBookings() {
        when(appointments.countBySlotId(10L)).thenReturn(1L);
        when(appointments.countBySlotIdAndStatusNot(10L, AppointmentStatus.CANCELLED))
                .thenReturn(3L);

        SlotRequest tooSmall = new SlotRequest(
                1L, slot.getAppointmentDate(), slot.getStartTime(),
                slot.getEndTime(), 2);

        assertThrows(IllegalArgumentException.class,
                () -> controller.updateSlot(10L, tooSmall, () -> "admin@test.com"));
        verify(slots, never()).save(any());
    }
}
