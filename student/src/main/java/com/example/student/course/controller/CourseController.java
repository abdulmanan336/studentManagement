package com.example.student.course.controller;

import com.example.student.course.dto.CourseDTO;
import com.example.student.course.service.CourseService;
import com.example.student.response.ApiResponseDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;


    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ApiResponseDTO<CourseDTO> createCourse(
            @Valid @RequestBody CourseDTO dto
    ) {

        CourseDTO course = courseService.createCourse(dto);

        return new ApiResponseDTO<>(
                true,
                "Course created successfully",
                course
        );
    }


    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ApiResponseDTO<Page<CourseDTO>> getCourses(
            @PageableDefault(page = 0, size = 10) Pageable pageable
    ) {

        Page<CourseDTO> courses =
                courseService.getAllCourses(pageable);

        return new ApiResponseDTO<>(
                true,
                "Courses fetched successfully",
                courses
        );
    }


    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public ApiResponseDTO<CourseDTO> getCourseById(
            @PathVariable String id
    ) {

        CourseDTO course =
                courseService.getCourseById(id);

        return new ApiResponseDTO<>(
                true,
                "Course fetched successfully",
                course
        );
    }


    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/code/{courseCode}")
    public ApiResponseDTO<CourseDTO> getCourseByCourseCode(
            @PathVariable String courseCode
    ) {

        CourseDTO course =
                courseService.getCourseByCourseCode(courseCode);

        return new ApiResponseDTO<>(
                true,
                "Course fetched successfully",
                course
        );
    }


    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ApiResponseDTO<CourseDTO> updateCourse(
            @PathVariable String id,
            @Valid @RequestBody CourseDTO dto
    ) {

        CourseDTO course =
                courseService.updateCourse(id, dto);

        return new ApiResponseDTO<>(
                true,
                "Course updated successfully",
                course
        );
    }


    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ApiResponseDTO<Void> deleteCourse(
            @PathVariable String id
    ) {

        courseService.deleteCourse(id);

        return new ApiResponseDTO<>(
                true,
                "Course deleted successfully",
                null
        );
    }
}