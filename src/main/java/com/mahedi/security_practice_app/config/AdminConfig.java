package com.mahedi.security_practice_app.config;

import com.mahedi.security_practice_app.Roles;
import com.mahedi.security_practice_app.entity.AppUser;
import com.mahedi.security_practice_app.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.UUID;

@Configuration
@Profile("classroom")
public class AdminConfig {

    @Bean
    public CommandLineRunner createAdmin(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args ->  {
            if (userRepository.existsByUsername("admin")) {
                return;
            }

            String password = UUID.randomUUID().toString();
            AppUser admin = new AppUser();
            admin.setUsername("admin");
            admin.setPasswordHash(passwordEncoder.encode(password));
            admin.setRole(Roles.ADMIN);
            userRepository.save(admin);
            System.out.println("Classroom admin password: "+password);
        };
    }
}
