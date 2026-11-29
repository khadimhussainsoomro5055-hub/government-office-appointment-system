package pk.edu.sibau.governmentappointment.controller;

import pk.edu.sibau.governmentappointment.config.SecurityConfig;
import pk.edu.sibau.governmentappointment.repository.AppointmentRepository;
import pk.edu.sibau.governmentappointment.repository.UserRepository;
import pk.edu.sibau.governmentappointment.service.BookingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(StaffController.class)
@Import(SecurityConfig.class)
class StaffControllerValidationTest {

    @Autowired
    private MockMvc mvc;

    @MockBean
    private UserRepository users;

    @MockBean
    private AppointmentRepository appointments;

    @MockBean
    private BookingService booking;

    @Test
    void missingStatusIsRejectedAsBadRequest() throws Exception {
        mvc.perform(post("/api/staff/appointments/1/status")
                        .with(user("staff").roles("STAFF"))
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void citizenCannotUpdateStaffQueue() throws Exception {
        mvc.perform(post("/api/staff/appointments/1/status")
                        .with(user("citizen").roles("CITIZEN"))
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"status\":\"ARRIVED\"}"))
                .andExpect(status().isForbidden());
    }
}
