package pk.edu.sibau.governmentappointment;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class PerformanceTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testApiResponseTime_ShouldBeUnder2Seconds() throws Exception {
        // 1. Start timer
        long startTime = System.currentTimeMillis();

        // 2. Execute the API call (using public services as an example)
        mockMvc.perform(get("/api/services"))
                .andExpect(status().isOk());

        // 3. Stop timer
        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        // 4. Print the time so you can screenshot the console for your report!
        System.out.println("✅ API Response Time: " + duration + " ms");

        // 5. Assert that it took less than 2000 milliseconds (2 seconds)
        assertTrue(duration < 2000, 
            "NFR-03 FAILED: API took " + duration + " ms, which is over the 2000ms threshold.");
    }
}