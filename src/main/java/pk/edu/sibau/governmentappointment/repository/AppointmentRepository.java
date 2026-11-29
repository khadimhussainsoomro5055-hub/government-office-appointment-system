package pk.edu.sibau.governmentappointment.repository;
import pk.edu.sibau.governmentappointment.model.*;import org.springframework.data.jpa.repository.*;import org.springframework.data.repository.query.Param;import java.time.*;import java.util.*;
public interface AppointmentRepository extends JpaRepository<Appointment,Long>{
long countBySlotIdAndStatusNot(Long slotId,AppointmentStatus status);
boolean existsBySlotIdAndCitizenIdAndStatusNot(Long slotId,Long citizenId,AppointmentStatus status);
Optional<Appointment> findByIdAndCitizenId(Long id, Long citizenId);
List<Appointment> findByCitizenIdOrderByAppointmentDateDescAppointmentTimeDesc(Long citizenId);
List<Appointment> findByAppointmentDateOrderByAppointmentTimeAsc(LocalDate date);
@Query("select a from Appointment a where (:status is null or a.status=:status) and a.appointmentDate between :from and :to order by a.appointmentDate,a.appointmentTime")
List<Appointment> summaryRange(@Param("from") LocalDate from,@Param("to") LocalDate to,@Param("status") AppointmentStatus status);
@Query("select a from Appointment a join a.citizen c where a.appointmentDate=:date and (:term is null or lower(a.referenceNumber)=lower(:term) or lower(c.fullName) like lower(concat('%',:term,'%'))) and (:status is null or a.status=:status) order by a.appointmentTime")
List<Appointment> searchQueue(@Param("date") LocalDate date,@Param("term") String term,@Param("status") AppointmentStatus status);
}