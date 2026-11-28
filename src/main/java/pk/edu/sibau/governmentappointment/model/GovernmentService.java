package pk.edu.sibau.governmentappointment.model;
import jakarta.persistence.*;import lombok.*;import java.time.LocalDateTime;
@Entity @Table(name="services") @Getter @Setter @NoArgsConstructor
public class GovernmentService {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
@Column(nullable=false,length=120) private String name;
@Column(nullable=false,length=1000) private String description;
@Column(nullable=false) private Integer durationMinutes;
@Column(nullable=false) private boolean active=true;
private LocalDateTime createdAt=LocalDateTime.now();
}