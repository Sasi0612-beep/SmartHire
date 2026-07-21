package com.SmartHire.demo.config;

import com.SmartHire.demo.entity.Student;
import com.SmartHire.demo.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Creates a dev test user on startup if it doesn't exist.
 */
@Component
public class TestUserCreator implements CommandLineRunner {

    private final StudentRepository studentRepository;
    private final PasswordEncoder passwordEncoder;

    public TestUserCreator(StudentRepository studentRepository, PasswordEncoder passwordEncoder) {
        this.studentRepository = studentRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        String email = "auto.user@example.com";
        if (!studentRepository.existsByEmail(email)) {
            Student s = new Student();
            s.setFirstName("Auto");
            s.setLastName("User");
            s.setEmail(email);
            s.setPhone("0000000000");
            s.setPassword(passwordEncoder.encode("Test@1234"));
            studentRepository.save(s);
            System.out.println("Created test user: " + email + " / Test@1234");
        } else {
            System.out.println("Test user already exists: " + email);
        }
    }
}
