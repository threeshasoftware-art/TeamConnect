
package com.projectplatform.projectplatform;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    public String registerStudent(Student student) {

        if (studentRepository.existsByEmail(student.getEmail())) {
            return "Email already registered!";
        }

        student.setPassword(passwordEncoder.encode(student.getPassword()));

        studentRepository.save(student);

        return "Registration successful!";
    }

    public boolean loginStudent(String email, String password) {

        Optional<Student> student = studentRepository.findByEmail(email);

        if (student.isPresent()) {
            return passwordEncoder.matches(
                password,
                student.get().getPassword()
            );
        }

        return false;
    }
}

