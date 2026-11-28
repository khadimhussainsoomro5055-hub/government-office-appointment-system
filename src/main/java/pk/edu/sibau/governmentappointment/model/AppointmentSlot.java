package pk.edu.sibau.governmentappointment.model;
import jakarta.persistence.*;import lombok.*;import java.time.*;
@Entity @Table(name="appointment_slots") @Getter @Setter @NoArgsConstructor
public class AppointmentSlot {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
@ManyToOne(optional=false) @JoinColumn(name="service_id") private GovernmentService service;
@Column(nullable=false) private LocalDate appointmentDate;
@Column(nullable=false) private LocalTime startTime;
@Column(nullable=false) private LocalTime endTime;
@Column(nullable=false) private Integer capacity;
@Column(nullable=false) private boolean active=true;
}