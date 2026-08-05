package com.example.student.domain;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = "students")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentDomain {

    @Id
    private String id;

    private String rollNumber;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private Integer age;
    private String gender;
    private String address;

    private String department;
    private String program;
    private Integer semester;
    private Double cgpa;

    private String status;
    private LocalDate admissionDate;


}