package com.SmartHire.demo.config;

import com.SmartHire.demo.entity.Student;
import com.SmartHire.demo.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Dev helper: on startup, encode any student passwords that look like plaintext.
 * This migrates existing test/dev users so authentication works with BCrypt.
 * NOTE: Enable only for non-production use. You can restrict with @Profile if desired.
 */
@Component
public class PasswordMigrationRunner implements CommandLineRunner {

    private final StudentRepository studentRepository;
    private final PasswordEncoder passwordEncoder;

    public PasswordMigrationRunner(StudentRepository studentRepository, PasswordEncoder passwordEncoder) {
        this.studentRepository = studentRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        List<Student> students = studentRepository.findAll();
        boolean changed = false;

        for (Student s : students) {
            String pw = s.getPassword();
            if (pw == null) continue;
            // naive check: BCrypt hashes start with $2a$, $2b$ or $2y$
            if (!pw.startsWith("$2a$") && !pw.startsWith("$2b$") && !pw.startsWith("$2y$")) {
                s.setPassword(passwordEncoder.encode(pw));
                changed = true;
            }
        }

        if (changed) {
            studentRepository.saveAll(students);
        }
    }
}
