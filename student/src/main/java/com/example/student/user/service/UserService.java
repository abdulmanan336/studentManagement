package com.example.student.user.service;

import com.example.student.user.dto.LoginRequest;
import com.example.student.user.dto.UserDTO;

public interface UserService {

    UserDTO register(UserDTO dto);

    String login(LoginRequest request);

}