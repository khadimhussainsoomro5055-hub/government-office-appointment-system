package pk.edu.sibau.governmentappointment.repository;

import pk.edu.sibau.governmentappointment.model.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.time.*;
import java.util.*;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    // ---------- SEAT / CAPACITY MATH ----------

    long countBySlotId(Long slotId);

    long countBySlotIdAndStatusNot(Long slotId, AppointmentStatus status);

    boolean existsBySlotIdAndCitizenIdAndStatusNot(Long slotId, Long citizenId, AppointmentStatus status);

    // ---------- CITIZEN COUNTERS ----------

    long countByCitizenIdAndStatusIn(Long citizenId, Collection<AppointmentStatus> statuses);

    long countByCitizenIdAndStatus(Long citizenId, AppointmentStatus status);

    // ---------- OWNER-SCOPED LOOKUPS ----------

    Optional<Appointment> findByIdAndCitizenId(Long id, Long citizenId);

    // ---------- LISTINGS ----------

    Page<Appointment> findByCitizenIdOrderByAppointmentDateDescAppointmentTimeDesc(Long citizenId, Pageable pageable);

    List<Appointment> findByAppointmentDateOrderByAppointmentTimeAsc(LocalDate date);

    // ---------- REPORTS ----------

    @Query("select a from Appointment a " +
           "where (:status is null or a.status = :status) " +
           "and a.appointmentDate between :from and :to " +
           "order by a.appointmentDate, a.appointmentTime")
    List<Appointment> summaryRange(@Param("from") LocalDate from,
                                   @Param("to") LocalDate to,
                                   @Param("status") AppointmentStatus status);

    // ---------- STAFF QUEUE ----------

    @Query("select a from Appointment a join a.citizen c " +
           "where a.appointmentDate = :date " +
           "and (:term is null " +
           "     or lower(a.referenceNumber) = lower(:term) " +
           "     or lower(c.fullName) like lower(concat('%', :term, '%'))) " +
           "and (:status is null or a.status = :status) " +
           "order by a.appointmentTime")
    Page<Appointment> searchQueue(@Param("date") LocalDate date,
                                  @Param("term") String term,
                                  @Param("status") AppointmentStatus status,
                                  Pageable pageable);
}