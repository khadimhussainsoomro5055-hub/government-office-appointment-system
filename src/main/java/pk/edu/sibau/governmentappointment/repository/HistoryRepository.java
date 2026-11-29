package pk.edu.sibau.governmentappointment.repository;

import java.util.Collection;

import pk.edu.sibau.governmentappointment.model.AppointmentStatusHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HistoryRepository extends JpaRepository<AppointmentStatusHistory, Long> {

    void deleteByAppointment_IdIn(Collection<Long> appointmentIds);
}
