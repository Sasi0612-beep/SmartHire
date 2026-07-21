package com.SmartHire.demo.service;

import com.SmartHire.demo.dto.LoginRequest;
import com.SmartHire.demo.entity.Student;
import java.util.List;

public interface StudentService {

    Student registerStudent(Student student);

    List<Student> getAllStudents();

    Student getStudentById(Long id);

    Object login(LoginRequest request);
}