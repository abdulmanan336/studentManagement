package com.example.student.course.repository;

import com.example.student.course.domain.CourseDomain;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface CourseRepository extends MongoRepository<CourseDomain, String> {

    Optional<CourseDomain> findByCourseCode(String courseCode);

}