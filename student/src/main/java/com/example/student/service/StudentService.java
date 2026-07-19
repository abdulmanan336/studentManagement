package com.example.student.service;

import com.example.student.dto.StudentDTO;
import java.util.List;

public interface StudentService {

    StudentDTO createStudent(StudentDTO dto);

    List<StudentDTO> getAllStudents();

    StudentDTO getStudentById(String id);

    StudentDTO updateStudent(String id, StudentDTO dto);

    void deleteStudent(String id);
}