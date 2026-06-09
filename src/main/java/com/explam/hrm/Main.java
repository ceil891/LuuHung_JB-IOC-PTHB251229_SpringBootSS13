package com.explam.hrm;

import com.explam.hrm.model.User;
import com.explam.hrm.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.security.autoconfigure.SecurityAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
@SpringBootApplication(exclude = { SecurityAutoConfiguration.class })
public class Main {

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Bean
    public CommandLineRunner initData(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.findByUsername("admin").isEmpty()) {
                User mockUser = new User("admin", passwordEncoder.encode("123"), "ADMIN");
                userRepository.save(mockUser);
                System.out.println(">>> ĐÃ KHỞI TẠO TÀI KHOẢN MẪU THÀNH CÔNG: username: admin | password: 123");
            }
        };
    }
}