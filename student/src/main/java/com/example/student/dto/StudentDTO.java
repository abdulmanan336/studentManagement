package com.example.student.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentDTO {


    @Schema(
            description = "Student first name",
            example = "Abdul"
    )
    @NotBlank
    private String firstName;


    @Schema(
            description = "Student last name",
            example = "Manan"
    )
    @NotBlank
    private String lastName;


    @Schema(
            description = "Student email address",
            example = "abdul@gmail.com"
    )
    @Email
    @NotBlank
    private String email;


    @Schema(
            description = "Student phone number",
            example = "03001234567"
    )
    @NotBlank
    private String phone;


    @Schema(
            description = "Student age should be 16 or above",
            example = "20"
    )
    @NotNull
    @Min(16)
    private Integer age;


    @Schema(
            description = "Student gender",
            example = "Male"
    )
    @NotBlank
    private String gender;


    @Schema(
            description = "Student home address",
            example = "Toba Tek Singh"
    )
    @NotBlank
    private String address;

}