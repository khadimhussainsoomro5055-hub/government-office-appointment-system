package pk.edu.sibau.governmentappointment.model;
import jakarta.persistence.*;import lombok.*;import java.time.*;
@Entity @Table(name="appointments",uniqueConstraints=@UniqueConstraint(columnNames="referenceNumber")) @Getter @Setter @NoArgsConstructor
public class Appointment {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
@Column(nullable=false,unique=true,length=24) private String referenceNumber;
@ManyToOne(optional=false) @JoinColumn(name="citizen_id") private User citizen;
@ManyToOne(optional=false) @JoinColumn(name="slot_id") private AppointmentSlot slot;
@Column(nullable=false) private LocalDate appointmentDate;
@Column(nullable=false) private LocalTime appointmentTime;
@Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private AppointmentStatus status=AppointmentStatus.BOOKED;
@Column(nullable=false,updatable=false) private LocalDateTime createdAt=LocalDateTime.now();
@Column(nullable=false) private LocalDateTime lastStatusChangeAt=LocalDateTime.now();
}