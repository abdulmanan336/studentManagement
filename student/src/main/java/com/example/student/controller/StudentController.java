package com.example.student.controller;

import com.example.student.dto.StudentDTO;
import com.example.student.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import com.example.student.response.ApiResponseDTO;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.UUID;

@Tag(
        name = "Student API",
        description = "APIs for managing students"
)
@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;


    @Operation(
            summary = "Create student",
            description = "Creates a new student record"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Student created successfully"
    )
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ApiResponseDTO<StudentDTO> createStudent(
            @Valid @RequestBody StudentDTO dto
    ) {

        StudentDTO student = studentService.createStudent(dto);

        return new ApiResponseDTO<>(
                true,
                "Student created successfully",
                student
        );
    }

    @Operation(
            summary = "Get all students",
            description = "Returns all students from database"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Students found successfully"
    )
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping
    public ApiResponseDTO<Page<StudentDTO>> getAllStudents(
            @PageableDefault(size = 10) Pageable pageable
    ) {

        Page<StudentDTO> students =
                studentService.getAllStudents(pageable);

        return new ApiResponseDTO<>(
                true,
                "Students fetched successfully",
                students
        );
    }

    @Operation(
            summary = "Get student by id",
            description = "Returns a single student using id"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Student found successfully"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Student not found"
    )
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping("/{id}")
    public ApiResponseDTO<StudentDTO> getStudentById(
            @PathVariable String id
    ) {

        StudentDTO student = studentService.getStudentById(id);

        return new ApiResponseDTO<>(
                true,
                "Student found successfully",
                student
        );
    }

    @Operation(
            summary = "Update student",
            description = "Updates existing student information"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Student updated successfully"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Student not found"
    )
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ApiResponseDTO<StudentDTO> updateStudent(
            @PathVariable String id,
            @Valid @RequestBody StudentDTO dto
    ) {

        StudentDTO student = studentService.updateStudent(id, dto);

        return new ApiResponseDTO<>(
                true,
                "Student updated successfully",
                student
        );
    }

    @Operation(
            summary = "Delete student",
            description = "Deletes student using id"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Student deleted successfully"
    )
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ApiResponseDTO<Void> deleteStudent(
            @PathVariable String id
    ) {

        studentService.deleteStudent(id);

        return new ApiResponseDTO<>(
                true,
                "Student deleted successfully",
                null
        );
    }
}