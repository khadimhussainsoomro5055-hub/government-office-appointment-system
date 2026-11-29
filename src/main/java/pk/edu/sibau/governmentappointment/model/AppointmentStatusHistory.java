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
@Entity @Table(name="appointment_status_history") 
public class AppointmentStatusHistory {

 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
@ManyToOne(optional=false)
@JoinColumn(name="appointment_id") private Appointment appointment;
@Enumerated(EnumType.STRING) private AppointmentStatus oldStatus;
@Enumerated(EnumType.STRING) @Column(nullable=false) private AppointmentStatus newStatus;
@ManyToOne(optional=false) @JoinColumn(name="actor_id") private User actor;
@Column(nullable=false) private LocalDateTime changedAt=LocalDateTime.now();
public Long getId() {
    return id;
}
public void setId(Long id) {
    this.id = id;
}
public Appointment getAppointment() {
    return appointment;
}
public void setAppointment(Appointment appointment) {
    this.appointment = appointment;
}
public AppointmentStatus getOldStatus() {
    return oldStatus;
}
public void setOldStatus(AppointmentStatus oldStatus) {
    this.oldStatus = oldStatus;
}
public AppointmentStatus getNewStatus() {
    return newStatus;
}
public void setNewStatus(AppointmentStatus newStatus) {
    this.newStatus = newStatus;
}
public User getActor() {
    return actor;
}
public void setActor(User actor) {
    this.actor = actor;
}
public LocalDateTime getChangedAt() {
    return changedAt;
}
public void setChangedAt(LocalDateTime changedAt) {
    this.changedAt = changedAt;
}
public AppointmentStatusHistory() {
}
public AppointmentStatusHistory(Long id, Appointment appointment, AppointmentStatus oldStatus,
        AppointmentStatus newStatus, User actor, LocalDateTime changedAt) {
    this.id = id;
    this.appointment = appointment;
    this.oldStatus = oldStatus;
    this.newStatus = newStatus;
    this.actor = actor;
    this.changedAt = changedAt;
}
}