package com.example.student.transformer;

import com.example.student.domain.StudentDomain;
import com.example.student.dto.StudentDTO;
import org.springframework.stereotype.Component;

@Component
public class StudentTransformer {

    // DTO → Domain
    public StudentDomain dtoToDomain(StudentDTO dto) {

        return StudentDomain.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .age(dto.getAge())
                .gender(dto.getGender())
                .address(dto.getAddress())
                .build();
    }

    // Domain → DTO
    public StudentDTO domainToDto(StudentDomain student) {

        return StudentDTO.builder()
                .firstName(student.getFirstName())
                .lastName(student.getLastName())
                .email(student.getEmail())
                .phone(student.getPhone())
                .age(student.getAge())
                .gender(student.getGender())
                .address(student.getAddress())
                .build();
    }
}