package pk.edu.sibau.governmentappointment.repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import pk.edu.sibau.governmentappointment.model.Role;
import pk.edu.sibau.governmentappointment.model.User;
public interface UserRepository extends JpaRepository<User,Long>{
    Optional<User> findByEmailIgnoreCase(String email);
    Optional<User> findByEmail(String email);

    boolean existsByEmailIgnoreCase(String email);
    List<User> findByRole(Role role);

    Page<User> findByRole(Role role, PageRequest of);
}