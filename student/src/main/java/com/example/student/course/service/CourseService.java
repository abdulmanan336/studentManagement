package com.example.student.course.service;

import com.example.student.course.dto.CourseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CourseService {

    CourseDTO createCourse(CourseDTO dto);

    Page<CourseDTO> getAllCourses(Pageable pageable);

    CourseDTO getCourseById(String id);

    CourseDTO getCourseByCourseCode(String courseCode);

    CourseDTO updateCourse(String id, CourseDTO dto);

    void deleteCourse(String id);
}