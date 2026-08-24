package com.example.student.course.service.impl;

import com.example.student.course.domain.CourseDomain;
import com.example.student.course.dto.CourseDTO;
import com.example.student.course.repository.CourseRepository;
import com.example.student.course.service.CourseService;
import com.example.student.course.transformer.CourseTransformer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository repository;
    private final CourseTransformer transformer;

    public CourseServiceImpl(
            CourseRepository repository,
            CourseTransformer transformer
    ) {
        this.repository = repository;
        this.transformer = transformer;
    }

    @Override
    public CourseDTO createCourse(CourseDTO dto) {

        repository.findByCourseCode(dto.getCourseCode())
                .ifPresent(existing -> {
                    throw new IllegalArgumentException(
                            "Course with code "
                                    + dto.getCourseCode()
                                    + " already exists"
                    );
                });

        CourseDomain course = transformer.dtoToDomain(dto);

        CourseDomain saved = repository.save(course);

        return transformer.domainToDto(saved);
    }


    @Override
    public Page<CourseDTO> getAllCourses(Pageable pageable) {

        return repository.findAll(pageable)
                .map(transformer::domainToDto);
    }


    @Override
    public CourseDTO getCourseById(String id) {

        CourseDomain course = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Course with id " + id + " not found"
                ));

        return transformer.domainToDto(course);
    }


    @Override
    public CourseDTO getCourseByCourseCode(String courseCode) {

        CourseDomain course = repository.findByCourseCode(courseCode)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Course with code "
                                + courseCode
                                + " not found"
                ));

        return transformer.domainToDto(course);
    }


    @Override
    public CourseDTO updateCourse(String id, CourseDTO dto) {

        CourseDomain existingCourse = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Course with id " + id + " not found"
                ));


        repository.findByCourseCode(dto.getCourseCode())
                .ifPresent(course -> {

                    if (!course.getId().equals(existingCourse.getId())) {

                        throw new IllegalArgumentException(
                                "Course with code "
                                        + dto.getCourseCode()
                                        + " already exists"
                        );
                    }
                });


        existingCourse.setCourseCode(dto.getCourseCode());
        existingCourse.setCourseName(dto.getCourseName());
        existingCourse.setCreditHours(dto.getCreditHours());
        existingCourse.setDepartment(dto.getDepartment());
        existingCourse.setSemester(dto.getSemester());
        existingCourse.setStatus(dto.getStatus());
        existingCourse.setDescription(dto.getDescription());


        CourseDomain updatedCourse =
                repository.save(existingCourse);


        return transformer.domainToDto(updatedCourse);
    }


    @Override
    public void deleteCourse(String id) {

        CourseDomain course = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Course with id " + id + " not found"
                ));

        repository.delete(course);
    }
}