package pk.edu.sibau.governmentappointment.repository;

import pk.edu.sibau.governmentappointment.model.AppointmentStatusHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HistoryRepository extends JpaRepository<AppointmentStatusHistory, Long> {}