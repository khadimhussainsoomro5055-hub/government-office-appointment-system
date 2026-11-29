package pk.edu.sibau.governmentappointment.repository;

import pk.edu.sibau.governmentappointment.model.*;
import org.springframework.data.jpa.repository.*;
import jakarta.persistence.LockModeType;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.*;

public interface SlotRepository extends JpaRepository<AppointmentSlot, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select s from AppointmentSlot s where s.id = :id")
    Optional<AppointmentSlot> findLockedById(@Param("id") Long id);

    List<AppointmentSlot> findByServiceIdAndActiveTrueAndAppointmentDateGreaterThanEqualOrderByAppointmentDateAscStartTimeAsc(
            Long serviceId, LocalDate date);
}