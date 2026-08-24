package com.example.student.course.transformer;

import com.example.student.course.domain.CourseDomain;
import com.example.student.course.dto.CourseDTO;
import org.springframework.stereotype.Component;

@Component
public class CourseTransformer {

    public CourseDomain dtoToDomain(CourseDTO dto) {

        return CourseDomain.builder()
                .courseCode(dto.getCourseCode())
                .courseName(dto.getCourseName())
                .creditHours(dto.getCreditHours())
                .department(dto.getDepartment())
                .semester(dto.getSemester())
                .status(dto.getStatus())
                .description(dto.getDescription())
                .build();
    }

    public CourseDTO domainToDto(CourseDomain course) {

        return CourseDTO.builder()
                .id(course.getId())
                .courseCode(course.getCourseCode())
                .courseName(course.getCourseName())
                .creditHours(course.getCreditHours())
                .department(course.getDepartment())
                .semester(course.getSemester())
                .status(course.getStatus())
                .description(course.getDescription())
                .build();
    }

}
