package pk.edu.sibau.governmentappointment.service;

import pk.edu.sibau.governmentappointment.config.OfficeHours;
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
        bookingService = new BookingService(slots, appointments, history, clock, new OfficeHours("09:00", "17:00"));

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

        lenient().when(slots.findLockedById(7L)).thenReturn(Optional.of(slot));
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

    @Test
    void citizenCannotCancelAnotherCitizensAppointment() {
        when(appointments.findByIdAndCitizenId(99L, 42L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> bookingService.cancel(99L, citizen));

        verify(appointments, never()).save(any(Appointment.class));
    }

    @Test
    void citizenCanCancelTheirOwnFutureBookedAppointment() {
        Appointment appointment = new Appointment();
        appointment.setId(15L);
        appointment.setCitizen(citizen);
        appointment.setSlot(slot);
        appointment.setAppointmentDate(slot.getAppointmentDate());
        appointment.setStatus(AppointmentStatus.BOOKED);
        when(appointments.findByIdAndCitizenId(15L, 42L)).thenReturn(Optional.of(appointment));

        bookingService.cancel(15L, citizen);

        assertEquals(AppointmentStatus.CANCELLED, appointment.getStatus());
        verify(appointments).save(appointment);
        verify(history).save(any(AppointmentStatusHistory.class));
    }

    @Test
    void rejectsInvalidAppointmentStatusTransition() {
        Appointment appointment = new Appointment();
        appointment.setId(18L);
        appointment.setStatus(AppointmentStatus.BOOKED);
        when(appointments.findById(18L)).thenReturn(Optional.of(appointment));

        assertThrows(IllegalArgumentException.class,
                () -> bookingService.changeStatus(18L, AppointmentStatus.COMPLETED, citizen));

        verify(appointments, never()).save(any(Appointment.class));
    }

    @Test
    void allowsNextAppointmentStatusTransition() {
        Appointment appointment = new Appointment();
        appointment.setId(19L);
        appointment.setStatus(AppointmentStatus.BOOKED);
        when(appointments.findById(19L)).thenReturn(Optional.of(appointment));

        Appointment updated = bookingService.changeStatus(19L, AppointmentStatus.ARRIVED, citizen);

        assertEquals(AppointmentStatus.ARRIVED, updated.getStatus());
        verify(appointments).save(appointment);
        verify(history).save(any(AppointmentStatusHistory.class));
    }


    @Test
    void rejectsSlotOutsideConfiguredOfficeHours() {
        slot.setStartTime(LocalTime.of(17, 0));
        slot.setEndTime(LocalTime.of(17, 20));

        IllegalArgumentException error = assertThrows(
                IllegalArgumentException.class,
                () -> bookingService.book(7L, citizen));

        assertEquals("The selected slot is outside office operating hours", error.getMessage());
        verify(appointments, never()).save(any(Appointment.class));
    }


    @Test
    void cancelledBookingReleasesCapacityForAnotherCitizen() {
        Appointment previous = new Appointment();
        previous.setId(21L);
        previous.setCitizen(citizen);
        previous.setSlot(slot);
        previous.setAppointmentDate(slot.getAppointmentDate());
        previous.setStatus(AppointmentStatus.BOOKED);
        when(appointments.findByIdAndCitizenId(21L, 42L)).thenReturn(Optional.of(previous));
        bookingService.cancel(21L, citizen);
        assertEquals(AppointmentStatus.CANCELLED, previous.getStatus());

        User nextCitizen = new User();
        nextCitizen.setId(43L);
        when(appointments.existsBySlotIdAndCitizenIdAndStatusNot(7L, 43L, AppointmentStatus.CANCELLED))
                .thenReturn(false);
        when(appointments.countBySlotIdAndStatusNot(7L, AppointmentStatus.CANCELLED)).thenReturn(1L);
        when(appointments.save(any(Appointment.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Appointment replacement = bookingService.book(7L, nextCitizen);

        assertEquals(AppointmentStatus.BOOKED, replacement.getStatus());
        assertEquals(nextCitizen, replacement.getCitizen());
    }

}
