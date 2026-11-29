package pk.edu.sibau.governmentappointment.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Clock;
import java.util.Map;

@RestController
public class OfficeConfigController {

    private final Clock officeClock;

    public OfficeConfigController(Clock officeClock) {
        this.officeClock = officeClock;
    }

    @GetMapping("/api/config/office")
    public Map<String, String> officeConfiguration() {
        return Map.of("timeZone", officeClock.getZone().getId());
    }
}
