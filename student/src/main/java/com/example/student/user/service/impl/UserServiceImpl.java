package com.example.student.user.service.impl;

import com.example.student.user.domain.UserDomain;
import com.example.student.user.dto.UserDTO;
import com.example.student.user.repository.UserRepository;
import com.example.student.user.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.student.security.JwtService;
import com.example.student.user.dto.LoginRequest;

@Service
public class UserServiceImpl implements UserService {


    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;


    public UserServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder,
                           JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }


    @Override
    public UserDTO register(UserDTO dto) {


        userRepository.findByEmail(dto.getEmail())
                .ifPresent(existing -> {
                    throw new IllegalArgumentException(
                            "User already exists with email: " + dto.getEmail()
                    );
                });


        UserDomain user = UserDomain.builder()
                .username(dto.getUsername())
                .email(dto.getEmail())
                .password(passwordEncoder.encode(dto.getPassword()))
                .role(dto.getRole())
                .build();


        UserDomain savedUser = userRepository.save(user);


        return UserDTO.builder()
                .username(savedUser.getUsername())
                .email(savedUser.getEmail())
                .password(null)
                .build();
    }


    @Override
    public String login(LoginRequest request) {

        UserDomain user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new IllegalArgumentException("Invalid email or password")
                );


        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        )) {

            throw new IllegalArgumentException("Invalid email or password");
        }


        return jwtService.generateToken(
                user.getEmail(),
                user.getRole()
        );
    }
}