package pk.edu.sibau.governmentappointment;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class PublicApiIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testViewServicesWithoutLogin() throws Exception {
        // Covers FR-03: Public can view active services
        mockMvc.perform(get("/api/services"))
                .andExpect(status().isOk());
    }

    @Test
    void testViewSlotsForService() throws Exception {
        // Covers FR-04: Public can view slots for a service ID
        mockMvc.perform(get("/api/services/1/slots"))
                .andExpect(status().isOk());
    }
}