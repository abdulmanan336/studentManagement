package com.example.student.service;

import com.example.student.dto.StudentDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface StudentService {

    StudentDTO createStudent(StudentDTO dto);

    Page<StudentDTO> getAllStudents(Pageable pageable);

    StudentDTO getStudentById(String id);

    StudentDTO updateStudent(String id, StudentDTO dto);

    void deleteStudent(String id);
}