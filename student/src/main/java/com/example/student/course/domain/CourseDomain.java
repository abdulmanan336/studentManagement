package com.example.student.course.domain;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Document(collection = "courses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseDomain {

    @Id
    private String id;

    private String courseCode;
    private String courseName;
    private Integer creditHours;
    private String department;
    private Integer semester;
    private String status;
    private String description;
}