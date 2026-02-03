package com.example.springboot_practice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Set;

@Data
@Document(collection = "users")
public class User {

    @Id
    String id;

    String name;
    @NotNull(message = "Email must not be empty")
    @Email(message = "Email is not valid")
    String email;
    String password;

    Set<String> roles;

    Address address;


}
