package pk.edu.sibau.governmentappointment;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class StaffWorkflowIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @WithMockUser(roles = "STAFF")
    void testStaffCanViewTodayQueue() throws Exception {
        mockMvc.perform(get("/api/staff/appointments"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = "STAFF")
    void testStaffSearch() throws Exception {
        mockMvc.perform(get("/api/staff/search?q=APT-2026"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = "CITIZEN")
    void testCitizenCannotViewStaffQueue() throws Exception {
        mockMvc.perform(get("/api/staff/appointments"))
                .andExpect(status().isForbidden());
    }
}