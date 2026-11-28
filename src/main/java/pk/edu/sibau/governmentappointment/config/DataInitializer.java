package pk.edu.sibau.governmentappointment.config;

import pk.edu.sibau.governmentappointment.model.*;
import pk.edu.sibau.governmentappointment.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean; // Changed
import org.springframework.context.annotation.Configuration; // Changed
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration public class DataInitializer {
@Bean CommandLineRunner initialAdministrator(UserRepository users,PasswordEncoder encoder)
{return args->{
    String email=System.getenv("APP_INITIAL_ADMIN_EMAIL"),password=System.getenv("APP_INITIAL_ADMIN_PASSWORD");
    if(email!=null&&!email.isBlank()&&password!=null&&!password.isBlank()&&!users.existsByEmailIgnoreCase(email.trim())){User u=new User();
        u.setFullName("System Administrator");
        u.setEmail(email.trim().toLowerCase());
        u.setPhone("0000000000");
        u.setPassword(encoder.encode(password));
        u.setRole(Role.ADMIN);
        users.save(u);
    }
};
}
}