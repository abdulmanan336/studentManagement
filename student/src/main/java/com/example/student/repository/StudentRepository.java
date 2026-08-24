package com.example.student.repository;

import com.example.student.domain.StudentDomain;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;


public interface StudentRepository extends MongoRepository<StudentDomain, String> {

    Optional<StudentDomain> findByEmail(String email);

    Optional<StudentDomain> findByRollNumber(String rollNumber);


}