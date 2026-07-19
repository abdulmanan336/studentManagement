package com.example.student.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ErrorResponseDTO {

    private String timestamp;
    private int status;
    private String message;
    private String path;

}