package com.example.student.service.impl;


import com.example.student.domain.StudentDomain;
import com.example.student.dto.StudentDTO;
import com.example.student.repository.StudentRepository;
import com.example.student.transformer.StudentTransformer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;

@ExtendWith(MockitoExtension.class)
public class StudentServiceImplTest {

    @Mock
    private StudentRepository  studentRepository;

    @Mock
    private StudentTransformer studentTransformer;

    @InjectMocks
    private StudentServiceImpl studentService;

    @Test
    void createStudent_ShouldCreateStudentSuccessfully() {
        StudentDTO dto = StudentDTO.builder()
                .firstName("Ayan")
                .lastName("Atif")
                .email("ayan@gmail.com")
                .phone("03001234567")
                .age(21)
                .gender("Male")
                .address("Toba Tek Singh")
                .build();

        StudentDomain domain = StudentDomain.builder()
                .firstName("Ayan")
                .lastName("Atif")
                .email("ayan@gmail.com")
                .phone("03001234567")
                .age(21)
                .gender("Male")
                .address("Toba Tek Singh")
                .build();

        when(studentTransformer.dtoToDomain(dto))
                .thenReturn(domain);

        when(studentRepository.save(domain))
                .thenReturn(domain);

        when(studentTransformer.domainToDto(domain))
                .thenReturn(dto);

        StudentDTO result = studentService.createStudent(dto);

        verify(studentTransformer).dtoToDomain(dto);
        verify(studentRepository).save(domain);
        verify(studentTransformer).domainToDto(domain);

        assertEquals(dto.getEmail(), result.getEmail());
        assertEquals(dto.getFirstName(), result.getFirstName());
        assertEquals(dto.getLastName(), result.getLastName());
    }

    @Test
    void createStudent_ShouldThrowException_WhenEmailAlreadyExists() {
        StudentDTO dto = StudentDTO.builder()
                .firstName("Ayan")
                .lastName("Atif")
                .email("ayan@gmail.com")
                .phone("03001234567")
                .age(21)
                .gender("Male")
                .address("Toba Tek Singh")
                .build();

        StudentDomain existingStudent = StudentDomain.builder()
                .firstName("Ayan")
                .lastName("Atif")
                .email("ayan@gmail.com")
                .phone("03001234567")
                .age(21)
                .gender("Male")
                .address("Toba Tek Singh")
                .build();

        when(studentRepository.findByEmail(dto.getEmail()))
                .thenReturn(Optional.of(existingStudent));

        IllegalArgumentException exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> studentService.createStudent(dto)
                );
        assertEquals(
                "Student with email " + dto.getEmail() + " already exists",
                exception.getMessage()
        );
        verify(studentTransformer, never()).dtoToDomain(any());
        verify(studentRepository).findByEmail(dto.getEmail());
        verify(studentRepository, never()).save(any());
    }

}
