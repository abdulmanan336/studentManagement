package com.example.student.transformer;

import com.example.student.domain.StudentDomain;
import com.example.student.dto.StudentDTO;
import org.springframework.stereotype.Component;

@Component
public class StudentTransformer {

    // DTO → Domain
    public StudentDomain dtoToDomain(StudentDTO dto) {

        return StudentDomain.builder()
                .id(dto.getId())
                .rollNumber(dto.getRollNumber())
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .age(dto.getAge())
                .gender(dto.getGender())
                .department(dto.getDepartment())
                .program(dto.getProgram())
                .semester(dto.getSemester())
                .cgpa(dto.getCgpa())
                .address(dto.getAddress())
                .status(dto.getStatus())
                .admissionDate(dto.getAdmissionDate())
                .build();
    }

    // Domain → DTO
    public StudentDTO domainToDto(StudentDomain student) {

        return StudentDTO.builder()
                .id(student.getId())
                .rollNumber(student.getRollNumber())
                .firstName(student.getFirstName())
                .lastName(student.getLastName())
                .email(student.getEmail())
                .phone(student.getPhone())
                .age(student.getAge())
                .gender(student.getGender())
                .department(student.getDepartment())
                .program(student.getProgram())
                .semester(student.getSemester())
                .cgpa(student.getCgpa())
                .address(student.getAddress())
                .status(student.getStatus())
                .admissionDate(student.getAdmissionDate())
                .build();
    }
}