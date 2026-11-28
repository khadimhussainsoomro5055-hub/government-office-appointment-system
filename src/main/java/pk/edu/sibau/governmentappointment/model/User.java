package pk.edu.sibau.governmentappointment.model;
import jakarta.persistence.*;import lombok.*;import java.time.LocalDateTime;
@Entity @Table(name="users",uniqueConstraints=@UniqueConstraint(columnNames="email")) @Getter @Setter @NoArgsConstructor
public class User {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
@Column(nullable=false,length=120) private String fullName;
@Column(nullable=false,length=190,unique=true) private String email;
@Column(nullable=false,length=30) private String phone;
@Column(nullable=false) private String password;
@Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private Role role=Role.CITIZEN;
@Column(nullable=false) private boolean active=true;
@Column(nullable=false,updatable=false) private LocalDateTime createdAt=LocalDateTime.now();
}