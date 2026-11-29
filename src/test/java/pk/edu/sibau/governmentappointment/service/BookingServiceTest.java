package pk.edu.sibau.governmentappointment.service;

import pk.edu.sibau.governmentappointment.model.*;
import pk.edu.sibau.governmentappointment.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {
    @Mock private SlotRepository slots;
    @Mock private AppointmentRepository appointments;
    @Mock private HistoryRepository history;

    private BookingService bookingService;
    private User citizen;
    private AppointmentSlot slot;

    @BeforeEach
    void setUp() {
        Clock clock = Clock.fixed(Instant.parse("2026-11-29T12:00:00Z"), ZoneId.of("Asia/Karachi"));
        bookingService = new BookingService(slots, appointments, history, clock);

        citizen = new User();
        citizen.setId(42L);
        citizen.setFullName("Test Citizen");

        GovernmentService service = new GovernmentService();
        service.setName("Identity Service");
        slot = new AppointmentSlot();
        slot.setId(7L);
        slot.setService(service);
        slot.setAppointmentDate(LocalDate.now(clock).plusDays(1));
        slot.setStartTime(LocalTime.of(10, 0));
        slot.setEndTime(LocalTime.of(10, 20));
        slot.setCapacity(2);

        when(slots.findLockedById(7L)).thenReturn(Optional.of(slot));
    }

    @Test
    void rejectsDuplicateActiveBookingForSameCitizenAndSlot() {
        when(appointments.existsBySlotIdAndCitizenIdAndStatusNot(7L, 42L, AppointmentStatus.CANCELLED))
                .thenReturn(true);

        IllegalArgumentException error = assertThrows(
                IllegalArgumentException.class,
                () -> bookingService.book(7L, citizen));

        assertEquals("You already have an active appointment for this slot", error.getMessage());
        verify(appointments, never()).save(any(Appointment.class));
    }

    @Test
    void rejectsBookingWhenSlotCapacityIsFull() {
        when(appointments.existsBySlotIdAndCitizenIdAndStatusNot(7L, 42L, AppointmentStatus.CANCELLED))
                .thenReturn(false);
        when(appointments.countBySlotIdAndStatusNot(7L, AppointmentStatus.CANCELLED)).thenReturn(2L);

        assertThrows(IllegalArgumentException.class, () -> bookingService.book(7L, citizen));
        verify(appointments, never()).save(any(Appointment.class));
    }

    @Test
    void createsBookingAndStatusHistoryWhenCapacityIsAvailable() {
        when(appointments.existsBySlotIdAndCitizenIdAndStatusNot(7L, 42L, AppointmentStatus.CANCELLED))
                .thenReturn(false);
        when(appointments.countBySlotIdAndStatusNot(7L, AppointmentStatus.CANCELLED)).thenReturn(1L);
        when(appointments.save(any(Appointment.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Appointment created = bookingService.book(7L, citizen);

        assertEquals(AppointmentStatus.BOOKED, created.getStatus());
        assertEquals(citizen, created.getCitizen());
        assertEquals(slot, created.getSlot());
        assertTrue(created.getReferenceNumber().startsWith("APT-2026"));
        verify(appointments).save(any(Appointment.class));
        verify(history).save(any(AppointmentStatusHistory.class));
    }
}
