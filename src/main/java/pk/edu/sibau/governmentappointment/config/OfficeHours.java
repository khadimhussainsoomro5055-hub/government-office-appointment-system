package pk.edu.sibau.governmentappointment.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.LocalTime;

@Component
public class OfficeHours {
    private final LocalTime opensAt;
    private final LocalTime closesAt;

    public OfficeHours(
            @Value("${app.office.open-time:09:00}") String opensAt,
            @Value("${app.office.close-time:17:00}") String closesAt) {
        this.opensAt = LocalTime.parse(opensAt);
        this.closesAt = LocalTime.parse(closesAt);
        if (!this.closesAt.isAfter(this.opensAt)) {
            throw new IllegalArgumentException("Office closing time must be after opening time");
        }
    }

    public boolean contains(LocalTime start, LocalTime end) {
        return start != null && end != null
                && !start.isBefore(opensAt)
                && end.isAfter(start)
                && !end.isAfter(closesAt);
    }
}
