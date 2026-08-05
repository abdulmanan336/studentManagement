package com.example.student.service.impl;


import com.example.student.domain.StudentDomain;
import com.example.student.dto.StudentDTO;
import com.example.student.exception.StudentNotFoundException;
import com.example.student.repository.StudentRepository;
import com.example.student.transformer.StudentTransformer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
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

    @Test
    void getStudentById_ShouldReturnStudent_WhenStudentExists() {
        String id = "1";

        StudentDomain student = StudentDomain.builder()
                .id(id)
                .firstName("Ayan")
                .lastName("Atif")
                .email("ayan@gmail.com")
                .phone("03001234567")
                .age(21)
                .gender("Male")
                .address("Toba Tek Singh")
                .build();

        StudentDTO dto = StudentDTO.builder()
                .firstName("Ayan")
                .lastName("Atif")
                .email("ayan@gmail.com")
                .phone("03001234567")
                .age(21)
                .gender("Male")
                .address("Toba Tek Singh")
                .build();

        when(studentRepository.findById(id))
                .thenReturn(Optional.of(student));
        when(studentTransformer.domainToDto(student))
                .thenReturn(dto);

        StudentDTO result = studentService.getStudentById(id);

        assertEquals("Ayan", result.getFirstName());
        assertEquals("ayan@gmail.com", result.getEmail());

        verify(studentRepository).findById(id);

        verify(studentTransformer).domainToDto(student);
    }

    @Test
    void getStudentById_ShouldThrowException_WhenStudentNotFound() {
        String id = "100";

        when(studentRepository.findById(id))
                .thenReturn(Optional.empty());

        StudentNotFoundException exception =
                assertThrows(
                        StudentNotFoundException.class,
                        () -> studentService.getStudentById(id)
                );
        assertEquals(
                "Student not found with id: " + id,
                exception.getMessage()
        );
        verify(studentRepository).findById(id);
        verify(studentTransformer, never()).domainToDto(any());


    }

    @Test
    void getAllStudents_ShouldReturnStudentsSuccessfully() {
        Pageable pageable = PageRequest.of(0, 10);

        StudentDomain student = StudentDomain.builder()
                .id("1")
                .firstName("Ayan")
                .lastName("Atif")
                .email("ayan@gmail.com")
                .phone("03001234567")
                .age(21)
                .gender("Male")
                .address("Toba Tek Singh")
                .build();


        List<StudentDomain> domainList = List.of(student);

        StudentDTO dto = StudentDTO.builder()
                .firstName("Ayan")
                .lastName("Atif")
                .email("ayan@gmail.com")
                .phone("03001234567")
                .age(21)
                .gender("Male")
                .address("Toba Tek Singh")
                .build();

        Page<StudentDomain> domainPage =
                new PageImpl<>(domainList);

        when(studentRepository.findAll(pageable))
                .thenReturn(domainPage);

        when(studentTransformer.domainToDto(student))
                .thenReturn(dto);

        Page<StudentDTO> result = studentService.getAllStudents(pageable);

        assertEquals(1, result.getTotalElements());

        assertEquals(
                "ayan@gmail.com",
                result.getContent().get(0).getEmail()
        );

        verify(studentRepository).findAll(pageable);

        verify(studentTransformer).domainToDto(student);

    }

    @Test
    void updateStudent_ShouldUpdateStudentSuccessfully() {
        String id = "1";

        StudentDTO dto = StudentDTO.builder()
                .firstName("Ayan Updated")
                .lastName("Atif")
                .email("ayan.updated@gmail.com")
                .phone("03111234567")
                .age(22)
                .gender("Male")
                .address("Lahore")
                .build();

        StudentDomain existingStudent = StudentDomain.builder()
                .id(id)
                .firstName("Ayan")
                .lastName("Atif")
                .email("ayan@gmail.com")
                .phone("03001234567")
                .age(21)
                .gender("Male")
                .address("Toba Tek Singh")
                .build();

        StudentDomain updatedStudent = StudentDomain.builder()
                .id(id)
                .firstName("Ayan Updated")
                .lastName("Atif")
                .email("ayan.updated@gmail.com")
                .phone("03111234567")
                .age(22)
                .gender("Male")
                .address("Lahore")
                .build();

        StudentDTO updatedDto = StudentDTO.builder()
                .firstName("Ayan Updated")
                .lastName("Atif")
                .email("ayan.updated@gmail.com")
                .phone("03111234567")
                .age(22)
                .gender("Male")
                .address("Lahore")
                .build();

        when(studentRepository.findById(id))
                .thenReturn(Optional.of(existingStudent));

        when(studentRepository.save(existingStudent))
                .thenReturn(updatedStudent);

        when(studentTransformer.domainToDto(updatedStudent))
                .thenReturn(updatedDto);

        StudentDTO result = studentService.updateStudent(id, dto);

        assertEquals("Ayan Updated", result.getFirstName());

        assertEquals(
                "ayan.updated@gmail.com",
                result.getEmail()
        );

        assertEquals(
                "Lahore",
                result.getAddress()
        );

        verify(studentRepository).findById(id);

        verify(studentRepository).save(existingStudent);

        verify(studentTransformer).domainToDto(updatedStudent);
    }

    @Test
    void updateStudent_ShouldThrowException_WhenStudentNotFound() {
        String id = "100";

        StudentDTO dto = StudentDTO.builder()
                .firstName("Ayan Updated")
                .lastName("Atif")
                .email("ayan.updated@gmail.com")
                .phone("03111234567")
                .age(22)
                .gender("Male")
                .address("Lahore")
                .build();

        when(studentRepository.findById(id))
                .thenReturn(Optional.empty());

        StudentNotFoundException exception =
                assertThrows(
                        StudentNotFoundException.class,
                        () -> studentService.updateStudent(id, dto)
                );

        assertEquals(
                "Student not found with id: " + id,
                exception.getMessage()
        );
        verify(studentRepository).findById(id);
        verify(studentRepository, never()).save(any());
        verify(studentTransformer, never()).domainToDto(any());
    }

    @Test
    void deleteStudent_ShouldDeleteStudentSuccessfully() {
        String id = "1";

        StudentDomain student = StudentDomain.builder()
                .id(id)
                .firstName("Ayan")
                .lastName("Atif")
                .email("ayan@gmail.com")
                .phone("03001234567")
                .age(21)
                .gender("Male")
                .address("Toba Tek Singh")
                .build();

        when(studentRepository.findById(id))
                .thenReturn(Optional.of(student));

        studentService.deleteStudent(id);

        verify(studentRepository).findById(id);

        verify(studentRepository).delete(student);
    }

    @Test
    void deleteStudent_ShouldThrowException_WhenStudentNotFound() {
        String id = "100";
        when(studentRepository.findById(id))
                .thenReturn(Optional.empty());
        StudentNotFoundException exception =
                assertThrows(
                        StudentNotFoundException.class,
                        () -> studentService.deleteStudent(id)
                );
        assertEquals(
                "Student not found with id: " + id,
                exception.getMessage()
        );
        verify(studentRepository).findById(id);
        verify(studentRepository, never())
                .delete(any());
    }
}
