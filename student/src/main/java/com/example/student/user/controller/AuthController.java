package com.example.student.user.controller;

import com.example.student.user.dto.LoginRequest;
import com.example.student.user.dto.UserDTO;
import com.example.student.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/auth")
public class AuthController {


    @Autowired
    private UserService userService;


    @PostMapping("/register")
    public UserDTO register(@RequestBody UserDTO dto) {

        return userService.register(dto);
    }
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        return userService.login(request);
    }
}