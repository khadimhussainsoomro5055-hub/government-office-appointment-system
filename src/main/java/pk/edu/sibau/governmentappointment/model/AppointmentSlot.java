package pk.edu.sibau.governmentappointment.model;
import jakarta.persistence.*;import lombok.*;import java.time.*;
@Entity @Table(name="appointment_slots") 
public class AppointmentSlot {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
@ManyToOne(optional=false) @JoinColumn(name="service_id") private GovernmentService service;
@Column(nullable=false) private LocalDate appointmentDate;
@Column(nullable=false) private LocalTime startTime;
@Column(nullable=false) private LocalTime endTime;
@Column(nullable=false) private Integer capacity;
@Column(nullable=false) private boolean active=true;
public Long getId() {
    return id;
}
public void setId(Long id) {
    this.id = id;
}
public GovernmentService getService() {
    return service;
}
public void setService(GovernmentService service) {
    this.service = service;
}
public LocalDate getAppointmentDate() {
    return appointmentDate;
}
public void setAppointmentDate(LocalDate appointmentDate) {
    this.appointmentDate = appointmentDate;
}
public LocalTime getStartTime() {
    return startTime;
}
public void setStartTime(LocalTime startTime) {
    this.startTime = startTime;
}
public LocalTime getEndTime() {
    return endTime;
}
public void setEndTime(LocalTime endTime) {
    this.endTime = endTime;
}
public Integer getCapacity() {
    return capacity;
}
public void setCapacity(Integer capacity) {
    this.capacity = capacity;
}
public boolean isActive() {
    return active;
}
public void setActive(boolean active) {
    this.active = active;
}
public AppointmentSlot() {
}
public AppointmentSlot(Long id, GovernmentService service, LocalDate appointmentDate, LocalTime startTime,
        LocalTime endTime, Integer capacity, boolean active) {
    this.id = id;
    this.service = service;
    this.appointmentDate = appointmentDate;
    this.startTime = startTime;
    this.endTime = endTime;
    this.capacity = capacity;
    this.active = active;
}
}