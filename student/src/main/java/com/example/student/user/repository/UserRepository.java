package com.example.student.user.repository;

import com.example.student.user.domain.UserDomain;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserRepository extends MongoRepository<UserDomain, String> {

    Optional<UserDomain> findByEmail(String email);

}