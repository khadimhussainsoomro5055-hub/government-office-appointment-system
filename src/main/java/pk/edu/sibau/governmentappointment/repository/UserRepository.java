package pk.edu.sibau.governmentappointment.repository;
import pk.edu.sibau.governmentappointment.model.*;import org.springframework.data.jpa.repository.JpaRepository;import java.util.*;
public interface UserRepository extends JpaRepository<User,Long>{Optional<User> findByEmailIgnoreCase(String email);boolean existsByEmailIgnoreCase(String email);List<User> findByRole(Role role);}