package pk.edu.sibau.governmentappointment.controller;

import pk.edu.sibau.governmentappointment.config.SecurityConfig;
import pk.edu.sibau.governmentappointment.model.User;
import pk.edu.sibau.governmentappointment.repository.AppointmentRepository;
import pk.edu.sibau.governmentappointment.repository.UserRepository;
import pk.edu.sibau.governmentappointment.service.BookingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CitizenController.class)
@Import(SecurityConfig.class)
class CitizenControllerSecurityTest {
    @Autowired private MockMvc mvc;

    @MockBean private UserRepository users;
    @MockBean private AppointmentRepository appointments;
    @MockBean private BookingService booking;

    @Test
    void citizenCanAccessOwnBookingList() throws Exception {
        User citizen = new User();
        citizen.setId(5L);
        when(users.findByEmailIgnoreCase("citizen")).thenReturn(Optional.of(citizen));
        when(appointments.findByCitizenIdOrderByAppointmentDateDescAppointmentTimeDesc(
                org.mockito.ArgumentMatchers.eq(5L), any())).thenReturn(Page.empty());

        mvc.perform(get("/api/citizen/bookings")
                        .with(user("citizen").roles("CITIZEN")))
                .andExpect(status().isOk());
    }

    @Test
    void staffRoleCannotAccessCitizenEndpoints() throws Exception {
        mvc.perform(get("/api/citizen/bookings")
                        .with(user("staff").roles("STAFF")))
                .andExpect(status().isForbidden());
    }

    @Test
    void missingSlotIdIsRejectedByRequestValidation() throws Exception {
        mvc.perform(post("/api/citizen/bookings")
                        .with(user("citizen").roles("CITIZEN"))
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void nonNumericSlotIdIsRejectedAsBadRequest() throws Exception {
        mvc.perform(post("/api/citizen/bookings")
                        .with(user("citizen").roles("CITIZEN"))
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"slotId\":\"not-a-number\"}"))
                .andExpect(status().isBadRequest());
    }
}
