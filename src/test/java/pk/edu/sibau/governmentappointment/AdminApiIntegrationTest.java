package pk.edu.sibau.governmentappointment;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class AdminApiIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @WithMockUser(roles = "ADMIN")
    void testCreateService_ShouldSucceed() throws Exception {
        String json = "{\"name\":\"Test Service\",\"description\":\"Desc\",\"durationMinutes\":30}";
        mockMvc.perform(post("/api/admin/services").with(csrf())
                .contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void testCreateStaff_ShouldSucceed() throws Exception {
        String json = "{\"fullName\":\"Test Staff\",\"email\":\"staff.test@test.com\",\"phone\":\"123456\",\"password\":\"Staff@123\"}";
        mockMvc.perform(post("/api/admin/staff").with(csrf())
                .contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = "CITIZEN")
    void testCreateServiceAsCitizen_ShouldReturn403() throws Exception {
        String json = "{\"name\":\"Hack\",\"description\":\"Hack\",\"durationMinutes\":30}";
        mockMvc.perform(post("/api/admin/services").with(csrf())
                .contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isForbidden());
    }
}