package com.example.student.service.impl;

import com.example.student.domain.StudentDomain;
import com.example.student.dto.StudentDTO;
import com.example.student.exception.StudentNotFoundException;
import com.example.student.repository.StudentRepository;
import com.example.student.service.StudentService;
import com.example.student.transformer.StudentTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository repository;

    @Autowired
    private StudentTransformer transformer;

    @Override
    public StudentDTO createStudent(StudentDTO dto) {

        repository.findByEmail(dto.getEmail())
                .ifPresent(existing -> {
                    throw new IllegalArgumentException("Student with email " + dto.getEmail() + " already exists");
                });

        StudentDomain student = transformer.dtoToDomain(dto);

        StudentDomain saved = repository.save(student);

        return transformer.domainToDto(saved);
    }

    @Override
    public List<StudentDTO> getAllStudents() {

        return repository.findAll()
                .stream()
                .map(transformer::domainToDto)
                .collect(Collectors.toList());
    }

    @Override
    public StudentDTO getStudentById(String id) {

        StudentDomain student = repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));

        return transformer.domainToDto(student);
    }

    @Override
    public StudentDTO updateStudent(String id, StudentDTO dto) {

        StudentDomain existing = repository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found with id: " + id)
                );

        existing.setFirstName(dto.getFirstName());
        existing.setLastName(dto.getLastName());
        existing.setEmail(dto.getEmail());
        existing.setPhone(dto.getPhone());
        existing.setAge(dto.getAge());
        existing.setGender(dto.getGender());
        existing.setAddress(dto.getAddress());

        StudentDomain updated = repository.save(existing);

        return transformer.domainToDto(updated);
    }

    @Override
    public void deleteStudent(String id) {

        StudentDomain student = repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));

        repository.delete(student);
    }
}