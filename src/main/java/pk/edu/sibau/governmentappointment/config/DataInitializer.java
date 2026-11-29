package pk.edu.sibau.governmentappointment.config;

import pk.edu.sibau.governmentappointment.model.*;
import pk.edu.sibau.governmentappointment.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initialAdministrator(UserRepository users, PasswordEncoder encoder) {
        return args -> {
            if (!users.findByRole(Role.ADMIN).isEmpty()) {
                return;
            }

            String email = System.getenv("APP_INITIAL_ADMIN_EMAIL");
            String password = System.getenv("APP_INITIAL_ADMIN_PASSWORD");

            if (email == null || email.isBlank() || password == null || password.isBlank()) {
                throw new IllegalStateException(
                        "No Administrator exists. Set APP_INITIAL_ADMIN_EMAIL and APP_INITIAL_ADMIN_PASSWORD.");
            }

            if (!isStrongPassword(password)) {
                throw new IllegalStateException(
                        "APP_INITIAL_ADMIN_PASSWORD must be at least 12 characters and contain uppercase, lowercase, digit and special character.");
            }

            String normalizedEmail = email.trim().toLowerCase();
            if (users.existsByEmailIgnoreCase(normalizedEmail)) {
                throw new IllegalStateException(
                        "The configured initial Administrator email already belongs to another account.");
            }

            User administrator = new User();
            administrator.setFullName("System Administrator");
            administrator.setEmail(normalizedEmail);
            administrator.setPhone("0000000000");
            administrator.setPassword(encoder.encode(password));
            administrator.setRole(Role.ADMIN);
            users.save(administrator);
        };
    }

    private boolean isStrongPassword(String password) {
        return password.length() >= 12
                && password.matches(".*[A-Z].*")
                && password.matches(".*[a-z].*")
                && password.matches(".*\\d.*")
                && password.matches(".*[^A-Za-z0-9].*");
    }
}
