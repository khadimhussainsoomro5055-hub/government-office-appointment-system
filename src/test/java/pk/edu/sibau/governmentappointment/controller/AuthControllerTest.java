package pk.edu.sibau.governmentappointment.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testAccessAdminRouteWithoutToken_ShouldReturn403() throws Exception {
        // Test Security: Accessing admin route without login
        mockMvc.perform(get("/api/admin/overview"))
                .andExpect(status().isForbidden()); 
    }

    @Test
    void testRegisterWithInvalidEmail_ShouldReturn400() throws Exception {
        String badJson = "{\"fullName\":\"Test\", \"email\":\"not-an-email\", \"phone\":\"123\", \"password\":\"Test@123\", \"confirmPassword\":\"Test@123\"}";
        
        // FIXED: Added .with(csrf()) to bypass the security filter and test the validation
        mockMvc.perform(post("/api/auth/register")
                .with(csrf()) 
                .contentType(MediaType.APPLICATION_JSON)
                .content(badJson))
                .andExpect(status().isBadRequest()); // Now expects 400 Bad Request
    }
}