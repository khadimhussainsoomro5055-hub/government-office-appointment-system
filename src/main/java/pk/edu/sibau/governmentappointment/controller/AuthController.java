package pk.edu.sibau.governmentappointment.controller;

import pk.edu.sibau.governmentappointment.dto.*;
import pk.edu.sibau.governmentappointment.model.User;
import pk.edu.sibau.governmentappointment.repository.UserRepository;
import pk.edu.sibau.governmentappointment.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.security.authentication.*;
import org.springframework.security.core.*;
import org.springframework.security.core.context.*;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService service;
    private final AuthenticationManager manager;
    private final UserRepository users;

    public AuthController(AuthService service, AuthenticationManager manager, UserRepository users) {
        this.service = service;
        this.manager = manager;
        this.users = users;
    }

    @GetMapping("/csrf")
    public Map<String, String> csrf(CsrfToken token) {
        return Map.of("token", token.getToken());
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegistrationRequest r) {
        User u = service.register(r);
        return ResponseEntity.status(201).body(Map.of(
                "id", u.getId(),
                "fullName", u.getFullName(),
                "email", u.getEmail()
        ));
    }

    @PostMapping("/login")
    public Map<String, Object> login(@Valid @RequestBody LoginRequest r,
                                     jakarta.servlet.http.HttpServletRequest request,
                                     jakarta.servlet.http.HttpServletResponse response) {
        Authentication auth = manager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        r.email().trim().toLowerCase(),
                        r.password()));
        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(auth);
        SecurityContextHolder.setContext(context);
        new HttpSessionSecurityContextRepository().saveContext(context, request, response);
        User u = users.findByEmailIgnoreCase(r.email().trim()).orElseThrow();
        return Map.of(
                "id", u.getId(),
                "fullName", u.getFullName(),
                "email", u.getEmail(),
                "role", u.getRole().name()
        );
    }

    @GetMapping("/me")
    public Map<String, Object> me(Authentication auth) {
        User u = users.findByEmailIgnoreCase(auth.getName()).orElseThrow();
        return Map.of(
                "id", u.getId(),
                "fullName", u.getFullName(),
                "email", u.getEmail(),
                "role", u.getRole().name()
        );
    }
}