package pk.edu.sibau.governmentappointment.service;

import pk.edu.sibau.governmentappointment.config.OfficeHours;
import pk.edu.sibau.governmentappointment.model.*;
import pk.edu.sibau.governmentappointment.repository.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import org.mockito.MockitoAnnotations;

public class BookingServiceTest {

    @Mock private SlotRepository slots;
    @Mock private AppointmentRepository appointments;
    @Mock private HistoryRepository history;

    private BookingService bookingService;
    private User citizen;
    private AppointmentSlot slot;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        // Supply the constructor dependencies explicitly. @InjectMocks previously
        // left Clock and OfficeHours null, causing tests to fail before assertions.
        Clock clock = Clock.systemDefaultZone();
        OfficeHours officeHours = new OfficeHours("09:00", "17:00");
        bookingService = new BookingService(slots, appointments, history, clock, officeHours);

        citizen = new User();
        citizen.setId(1L);

        slot = new AppointmentSlot();
        slot.setId(10L);
        slot.setActive(true);
        slot.setCapacity(1); // Boundary Value: capacity is 1
        slot.setAppointmentDate(LocalDate.now(clock).plusDays(1));
        slot.setStartTime(LocalTime.of(10, 0));
        slot.setEndTime(LocalTime.of(10, 30));

        GovernmentService service = new GovernmentService();
        service.setActive(true);
        slot.setService(service);
    }

    // --- NEGATIVE TESTING (Equivalence Partitioning) ---
    @Test
    void testBookPastSlot_ShouldThrowException() {
        slot.setAppointmentDate(LocalDate.now().minusDays(1));
        when(slots.findLockedById(10L)).thenReturn(Optional.of(slot));

        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> bookingService.book(10L, citizen));

        assertEquals("Only future appointment dates can be booked", exception.getMessage());
    }

    // --- BOUNDARY VALUE ANALYSIS ---
    @Test
    void testBookFullSlot_ShouldThrowException() {
        when(slots.findLockedById(10L)).thenReturn(Optional.of(slot));
        when(appointments.countBySlotIdAndStatusNot(10L, AppointmentStatus.CANCELLED))
                .thenReturn(1L);

        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> bookingService.book(10L, citizen));

        assertEquals("Slot is full/unavailable", exception.getMessage());
    }

    // --- DUPLICATE BOOKING REGRESSION (DEF-06) ---
    @Test
    void testBookSameSlotTwiceForSameCitizen_ShouldRejectDuplicate() {
        when(slots.findLockedById(10L)).thenReturn(Optional.of(slot));
        when(appointments.existsBySlotIdAndCitizenIdAndStatusNot(
                10L, 1L, AppointmentStatus.CANCELLED)).thenReturn(true);
        when(appointments.countBySlotIdAndStatusNot(10L, AppointmentStatus.CANCELLED))
                .thenReturn(1L);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> bookingService.book(10L, citizen));

        assertEquals(
                "You already have an active appointment for this slot",
                exception.getMessage());
        verify(appointments, never()).save(any(Appointment.class));
        verify(history, never()).save(any());
    }

    // --- POSITIVE TESTING ---
    @Test
    void testBookValidSlot_ShouldGenerateReference() {
        when(slots.findLockedById(10L)).thenReturn(Optional.of(slot));
        when(appointments.countBySlotIdAndStatusNot(10L, AppointmentStatus.CANCELLED))
                .thenReturn(0L);
        when(appointments.save(any(Appointment.class))).thenAnswer(i -> i.getArgument(0));

        Appointment result = bookingService.book(10L, citizen);

        assertNotNull(result);
        assertTrue(result.getReferenceNumber().startsWith("APT-"));
        assertEquals(AppointmentStatus.BOOKED, result.getStatus());
        verify(history, times(1)).save(any());
    }
}
