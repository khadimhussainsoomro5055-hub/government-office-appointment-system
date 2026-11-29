package pk.edu.sibau.governmentappointment.repository;

import pk.edu.sibau.governmentappointment.model.GovernmentService;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface GovernmentServiceRepository extends JpaRepository<GovernmentService, Long> {
    List<GovernmentService> findByActiveTrueOrderByNameAsc();
}