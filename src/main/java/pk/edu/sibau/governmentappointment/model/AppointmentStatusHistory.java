package pk.edu.sibau.governmentappointment.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "appointment_status_history")
@Getter
@Setter
@NoArgsConstructor
public class AppointmentStatusHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "appointment_id")
    private Appointment appointment;

    @Enumerated(EnumType.STRING)
    private AppointmentStatus oldStatus;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AppointmentStatus newStatus;

    @ManyToOne(optional = false)
    @JoinColumn(name = "actor_id")
    private User actor;

    @Column(nullable = false)
    private LocalDateTime changedAt = LocalDateTime.now();

    public void setAppointment(Appointment a) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void setOldStatus(AppointmentStatus old) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void setNewStatus(AppointmentStatus next) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void setActor(User actor) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}