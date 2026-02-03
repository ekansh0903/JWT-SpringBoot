package com.example.springboot_practice.Controller;

import com.example.springboot_practice.Repository.UserRepository;
import com.example.springboot_practice.dto.User;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import static org.springframework.web.servlet.function.ServerResponse.status;


@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    public UserRepository userRepository;


    @GetMapping("/test")
    public String test(){
        return "Hello Ekansh";
    }

//    @PostMapping("/save")
//    public ResponseEntity<User> saveUser(@Valid @RequestBody User user)  {
//        User savedUser = userRepository.save(user);
//        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
//    }

    @GetMapping("/getAll")
    public ResponseEntity<List<User>> getAllUser (){
//        List<User> userList = new ArrayList<>();
        List<User> userList = userRepository.findAll();
        return ResponseEntity.status(HttpStatus.OK).body(userList);

    }

    @GetMapping("/getUserById/{id}")
    public ResponseEntity<Optional<User>> getUserById(@PathVariable String id){
        Optional<User> user = userRepository.findById(id);
        return ResponseEntity.status(HttpStatus.OK).body(user);
    }

    @DeleteMapping("/deleteUserById/{id}")
    public ResponseEntity<Optional<User>> deleteUserById(@PathVariable String id){
        Optional<User> user = userRepository.findById(id);
        userRepository.deleteById(id);
        return ResponseEntity.status(HttpStatus.OK).body(user);
    }

}
