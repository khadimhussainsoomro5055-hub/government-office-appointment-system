package pk.edu.sibau.governmentappointment.repository;

import pk.edu.sibau.governmentappointment.model.AdminAuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminAuditLogRepository extends JpaRepository<AdminAuditLog, Long> {
}
