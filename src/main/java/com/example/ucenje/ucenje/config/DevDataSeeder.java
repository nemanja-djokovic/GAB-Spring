package com.example.ucenje.ucenje.config;

import com.example.ucenje.ucenje.repository.UserRepository;
import com.example.ucenje.ucenje.model.User;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DevDataSeeder {

    @Bean
    CommandLineRunner seed(UserRepository repo, PasswordEncoder encoder) {
        return args -> {
            if (!repo.existsByEmail("test@test.com")) {
                User u = new User();
                u.setEmail("test@test.com");
                u.setPassword(encoder.encode("password123"));
                u.setIsActive((short)1);          // is_active
                u.setUserRole(1);         // user_role
                u.setUserType(1);         // user_type
                repo.save(u);
            }
        };
    }
}