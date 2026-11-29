package pk.edu.sibau.governmentappointment.service;

import pk.edu.sibau.governmentappointment.dto.RegistrationRequest;
import pk.edu.sibau.governmentappointment.model.*;
import pk.edu.sibau.governmentappointment.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UserRepository users;
    private final PasswordEncoder encoder;

    public AuthService(UserRepository users, PasswordEncoder encoder) {
        this.users = users;
        this.encoder = encoder;
    }

    @Transactional
    public User register(RegistrationRequest r) {
        if (!r.password().equals(r.confirmPassword())) {
            throw new IllegalArgumentException("Passwords do not match");
        }
        String email = r.email().trim().toLowerCase();
        if (users.existsByEmailIgnoreCase(email)) {
            throw new IllegalArgumentException("This email is already registered");
        }
        User u = new User();
        u.setFullName(r.fullName().trim());
        u.setEmail(email);
        u.setPhone(r.phone().trim());
        u.setPassword(encoder.encode(r.password()));
        u.setRole(Role.CITIZEN);
        return users.save(u);
    }
}