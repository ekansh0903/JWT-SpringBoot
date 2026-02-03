package com.example.springboot_practice.dto;


import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LoginRequest {

    @NotNull
    public String email;

    @NotNull
    public String password;
}
