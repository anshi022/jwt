package com.example.jwtapp.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProfileRequest {

    @NotBlank
    private String branch;

    @NotBlank
    private String department;

    @NotBlank
    private String rollno;

}