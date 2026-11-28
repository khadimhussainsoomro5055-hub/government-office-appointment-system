package pk.edu.sibau.governmentappointment.model;
import jakarta.persistence.*;import lombok.*;import java.time.LocalDateTime;
@Entity @Table(name="services") 
public class GovernmentService {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
@Column(nullable=false,length=120) private String name;
@Column(nullable=false,length=1000) private String description;
@Column(nullable=false) private Integer durationMinutes;
@Column(nullable=false) private boolean active=true;
private LocalDateTime createdAt=LocalDateTime.now();
public Long getId() {
    return id;
}
public void setId(Long id) {
    this.id = id;
}
public String getName() {
    return name;
}
public void setName(String name) {
    this.name = name;
}
public String getDescription() {
    return description;
}
public void setDescription(String description) {
    this.description = description;
}
public Integer getDurationMinutes() {
    return durationMinutes;
}
public void setDurationMinutes(Integer durationMinutes) {
    this.durationMinutes = durationMinutes;
}
public boolean isActive() {
    return active;
}
public void setActive(boolean active) {
    this.active = active;
}
public LocalDateTime getCreatedAt() {
    return createdAt;
}
public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
}
public GovernmentService() {
}
public GovernmentService(Long id, String name, String description, Integer durationMinutes, boolean active,
        LocalDateTime createdAt) {
    this.id = id;
    this.name = name;
    this.description = description;
    this.durationMinutes = durationMinutes;
    this.active = active;
    this.createdAt = createdAt;
}
}