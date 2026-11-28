package pk.edu.sibau.governmentappointment.model;
import jakarta.persistence.*;import lombok.*;import java.time.*;
@Entity @Table(name="appointments",uniqueConstraints=@UniqueConstraint(columnNames="referenceNumber")) 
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
public Long getId() {
    return id;
}
public void setId(Long id) {
    this.id = id;
}
public String getReferenceNumber() {
    return referenceNumber;
}
public void setReferenceNumber(String referenceNumber) {
    this.referenceNumber = referenceNumber;
}
public User getCitizen() {
    return citizen;
}
public void setCitizen(User citizen) {
    this.citizen = citizen;
}
public AppointmentSlot getSlot() {
    return slot;
}
public void setSlot(AppointmentSlot slot) {
    this.slot = slot;
}
public LocalDate getAppointmentDate() {
    return appointmentDate;
}
public void setAppointmentDate(LocalDate appointmentDate) {
    this.appointmentDate = appointmentDate;
}
public LocalTime getAppointmentTime() {
    return appointmentTime;
}
public void setAppointmentTime(LocalTime appointmentTime) {
    this.appointmentTime = appointmentTime;
}
public AppointmentStatus getStatus() {
    return status;
}
public void setStatus(AppointmentStatus status) {
    this.status = status;
}
public LocalDateTime getCreatedAt() {
    return createdAt;
}
public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
}
public LocalDateTime getLastStatusChangeAt() {
    return lastStatusChangeAt;
}
public void setLastStatusChangeAt(LocalDateTime lastStatusChangeAt) {
    this.lastStatusChangeAt = lastStatusChangeAt;
}

 public Appointment() {
}
public Appointment(Long id, String referenceNumber, User citizen, AppointmentSlot slot, LocalDate appointmentDate,
        LocalTime appointmentTime, AppointmentStatus status, LocalDateTime createdAt,
        LocalDateTime lastStatusChangeAt) {
    this.id = id;
    this.referenceNumber = referenceNumber;
    this.citizen = citizen;
    this.slot = slot;
    this.appointmentDate = appointmentDate;
    this.appointmentTime = appointmentTime;
    this.status = status;
    this.createdAt = createdAt;
    this.lastStatusChangeAt = lastStatusChangeAt;
}
}