package com.example.security_mysql;

import com.example.security_mysql.model.User;
import com.example.security_mysql.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class TestInsertUser {
    @Bean
    public CommandLineRunner init(UserRepository repo) {
        return args -> {
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            String pass = encoder.encode("1234");

            User u = new User();
            u.setEmail("test@gmail.com");
            u.setPassword(pass);
            u.setRole("ROLE_USER");

            repo.save(u);
            System.out.println("USUARIO CREADO");
        };
    }

}
