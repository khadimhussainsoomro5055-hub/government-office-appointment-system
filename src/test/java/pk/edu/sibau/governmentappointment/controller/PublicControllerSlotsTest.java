package pk.edu.sibau.governmentappointment.controller;

import pk.edu.sibau.governmentappointment.config.OfficeHours;
import pk.edu.sibau.governmentappointment.config.SecurityConfig;
import pk.edu.sibau.governmentappointment.model.*;
import pk.edu.sibau.governmentappointment.repository.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;
import java.time.*;
import java.util.List;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PublicController.class)
@Import({SecurityConfig.class, OfficeHours.class})
class PublicControllerSlotsTest {
    @Autowired private MockMvc mvc;
    @MockBean private GovernmentServiceRepository services;
    @MockBean private SlotRepository slots;
    @MockBean private AppointmentRepository appointments;
    @MockBean private UserRepository users;

    @Test
    void slotListReturnsOkAndRemainingSeats() throws Exception {
        AppointmentSlot slot = new AppointmentSlot();
        slot.setId(7L);
        slot.setAppointmentDate(LocalDate.now().plusDays(2));
        slot.setStartTime(LocalTime.of(10, 0));
        slot.setEndTime(LocalTime.of(10, 30));
        slot.setCapacity(3);
        when(slots.findByServiceIdAndActiveTrueAndAppointmentDateGreaterThanEqualOrderByAppointmentDateAscStartTimeAsc(
                eq(1L), any())).thenReturn(List.of(slot));
        when(appointments.countBySlotIdAndStatusNot(7L, AppointmentStatus.CANCELLED)).thenReturn(1L);

        mvc.perform(get("/api/services/1/slots"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].available").value(2));
    }
}