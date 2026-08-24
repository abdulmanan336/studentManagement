package com.example.student.service.impl;

import com.example.student.domain.StudentDomain;
import com.example.student.dto.StudentDTO;
import com.example.student.exception.StudentNotFoundException;
import com.example.student.repository.StudentRepository;
import com.example.student.service.StudentService;
import com.example.student.transformer.StudentTransformer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Service
public class StudentServiceImpl implements StudentService {
    private static final Logger log =
            LoggerFactory.getLogger(StudentServiceImpl.class);

    @Autowired
    private StudentRepository repository;

    @Autowired
    private StudentTransformer transformer;

    @Override
    public StudentDTO createStudent(StudentDTO dto) {

        log.info("Creating student with email: {}", dto.getEmail());

        repository.findByEmail(dto.getEmail())
                .ifPresent(existing -> {
                    log.warn("Student already exists with email: {}", dto.getEmail());
                    throw new IllegalArgumentException(
                            "Student with email " + dto.getEmail() + " already exists"
                    );
                });

        repository.findByRollNumber(dto.getRollNumber())
                .ifPresent(existing -> {
                    log.warn("Student already exists with roll number: {}", dto.getRollNumber());
                    throw new IllegalArgumentException(
                            "Student with roll number " + dto.getRollNumber() + " already exists"
                    );
                });

        StudentDomain student = transformer.dtoToDomain(dto);


        StudentDomain saved = repository.save(student);

        log.info("Student created successfully with id: {}", saved.getId());

        return transformer.domainToDto(saved);
    }

    @Override
    public Page<StudentDTO> getAllStudents(Pageable pageable) {

        log.info("Fetching students with page: {}, size: {}",
                pageable.getPageNumber(),
                pageable.getPageSize());

        Page<StudentDTO> students = repository.findAll(pageable)
                .map(transformer::domainToDto);

        log.info("Students fetched successfully. Total elements: {}",
                students.getTotalElements());

        return students;
    }

    @Override
    public StudentDTO getStudentById(String id) {

        log.info("Fetching student with id: {}", id);

        StudentDomain student = repository.findById(id)
                .orElseThrow(() -> {
                    log.error("Student not found with id: {}", id);
                    return new StudentNotFoundException(
                            "Student not found with id: " + id
                    );
                });

        log.info("Student found successfully with id: {}", id);

        return transformer.domainToDto(student);
    }

    @Override
    public StudentDTO updateStudent(String id, StudentDTO dto) {

        log.info("Updating student with id: {}", id);

        StudentDomain existing = repository.findById(id)
                .orElseThrow(() -> {
                    log.error("Student not found for update with id: {}", id);
                    return new StudentNotFoundException(
                            "Student not found with id: " + id
                    );
                });


        existing.setFirstName(dto.getFirstName());
        existing.setLastName(dto.getLastName());
        existing.setEmail(dto.getEmail());
        existing.setPhone(dto.getPhone());
        existing.setAge(dto.getAge());
        existing.setGender(dto.getGender());
        existing.setAddress(dto.getAddress());


        StudentDomain updated = repository.save(existing);

        log.info("Student updated successfully with id: {}", updated.getId());

        return transformer.domainToDto(updated);
    }

    @Override
    public void deleteStudent(String id) {

        log.info("Deleting student with id: {}", id);

        StudentDomain student = repository.findById(id)
                .orElseThrow(() -> {
                    log.error("Student not found for delete with id: {}", id);
                    return new StudentNotFoundException(
                            "Student not found with id: " + id
                    );
                });


        repository.delete(student);

        log.info("Student deleted successfully with id: {}", id);
    }
}