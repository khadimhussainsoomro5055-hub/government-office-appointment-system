package pk.edu.sibau.governmentappointment.service;

import pk.edu.sibau.governmentappointment.model.*;
import pk.edu.sibau.governmentappointment.repository.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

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
    @InjectMocks private BookingService bookingService;

    private User citizen;
    private AppointmentSlot slot;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        citizen = new User(); citizen.setId(1L);
        slot = new AppointmentSlot();
        slot.setId(10L);
        slot.setActive(true);
        slot.setCapacity(1); // Boundary Value: Capacity is 1
        slot.setAppointmentDate(LocalDate.now().plusDays(1)); // Future date
        slot.setStartTime(LocalTime.of(10, 0));
        
        GovernmentService service = new GovernmentService();
        service.setActive(true);
        slot.setService(service);
    }

    // --- NEGATIVE TESTING (Equivalence Partitioning) ---
    @Test
    void testBookPastSlot_ShouldThrowException() {
        slot.setAppointmentDate(LocalDate.now().minusDays(1)); // Past date
        when(slots.findLockedById(10L)).thenReturn(Optional.of(slot));

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            bookingService.book(10L, citizen);
        });
        assertEquals("Only future appointment dates can be booked", exception.getMessage());
    }

    // --- BOUNDARY VALUE ANALYSIS ---
    @Test
    void testBookFullSlot_ShouldThrowException() {
        // Slot capacity is 1, but there is already 1 booking
        when(slots.findLockedById(10L)).thenReturn(Optional.of(slot));
        when(appointments.countBySlotIdAndStatusNot(10L, AppointmentStatus.CANCELLED)).thenReturn(1L);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            bookingService.book(10L, citizen);
        });
        assertEquals("Slot is full/unavailable", exception.getMessage());
    }

    // --- POSITIVE TESTING ---
    @Test
    void testBookValidSlot_ShouldGenerateReference() {
        when(slots.findLockedById(10L)).thenReturn(Optional.of(slot));
        when(appointments.countBySlotIdAndStatusNot(10L, AppointmentStatus.CANCELLED)).thenReturn(0L);
        when(appointments.save(any(Appointment.class))).thenAnswer(i -> i.getArgument(0));

        Appointment result = bookingService.book(10L, citizen);

        assertNotNull(result);
        assertTrue(result.getReferenceNumber().startsWith("APT-"));
        assertEquals(AppointmentStatus.BOOKED, result.getStatus());
        verify(history, times(1)).save(any());
    }
}
