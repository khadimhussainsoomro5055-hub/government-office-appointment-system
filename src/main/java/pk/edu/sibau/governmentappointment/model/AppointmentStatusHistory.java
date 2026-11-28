package pk.edu.sibau.governmentappointment.model;
import jakarta.persistence.*;import lombok.*;import java.time.LocalDateTime;
@Entity @Table(name="appointment_status_history") @Getter @Setter @NoArgsConstructor
public class AppointmentStatusHistory {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
@ManyToOne(optional=false) @JoinColumn(name="appointment_id") private Appointment appointment;
@Enumerated(EnumType.STRING) private AppointmentStatus oldStatus;
@Enumerated(EnumType.STRING) @Column(nullable=false) private AppointmentStatus newStatus;
@ManyToOne(optional=false) @JoinColumn(name="actor_id") private User actor;
@Column(nullable=false) private LocalDateTime changedAt=LocalDateTime.now();
}