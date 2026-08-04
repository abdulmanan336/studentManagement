package com.example.student.controller;

import com.example.student.dto.StudentDTO;
import com.example.student.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.access.prepost.PreAuthorize;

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
    public StudentDTO createStudent(
            @Valid @RequestBody StudentDTO dto
    ) {
        return studentService.createStudent(dto);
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
    public Page<StudentDTO> getAllStudents(@PageableDefault(size = 10) Pageable pageable) {

        return studentService.getAllStudents(pageable);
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
    public StudentDTO getStudentById(
            @PathVariable String id
    ) {

        return studentService.getStudentById(id);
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
    public StudentDTO updateStudent(
            @PathVariable String id,
            @Valid @RequestBody StudentDTO dto
    ) {

        return studentService.updateStudent(id, dto);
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
    public void deleteStudent(
            @PathVariable String id
    ) {

        studentService.deleteStudent(id);
    }
}