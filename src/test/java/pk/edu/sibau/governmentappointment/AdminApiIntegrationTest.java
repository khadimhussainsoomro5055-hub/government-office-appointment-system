package pk.edu.sibau.governmentappointment;

import java.util.Optional;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import pk.edu.sibau.governmentappointment.model.User;


@SpringBootTest
@AutoConfigureMockMvc
public class AdminApiIntegrationTest {

    public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);   // <-- add this line
}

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
        String json = "{\"fullName\":\"Test Staff\",\"email\":\"staffhr.test@test.com\",\"phone\":\"123456\",\"password\":\"Staff@123\"}";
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

    @Autowired private UserRepository users;

    @AfterEach
    void cleanup() {
        users.findByEmail("staffhr.test@test.com").ifPresent(users::delete);
    }

}