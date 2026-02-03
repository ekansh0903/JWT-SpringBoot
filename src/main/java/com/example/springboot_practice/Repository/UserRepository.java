package com.example.springboot_practice.Repository;

import com.example.springboot_practice.dto.User;
import com.mongodb.client.MongoClient;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, String> {
    User findByEmail(String email);

    boolean existsByEmail(String email);

}
