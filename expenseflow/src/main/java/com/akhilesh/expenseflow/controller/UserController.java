package com.akhilesh.expenseflow.controller;

import com.akhilesh.expenseflow.dto.LoginRequestDTO;
import com.akhilesh.expenseflow.dto.LoginResponseDTO;
import com.akhilesh.expenseflow.dto.UserRequestDTO;
import com.akhilesh.expenseflow.dto.UserResponseDTO;
import com.akhilesh.expenseflow.service.UserService;
import com.akhilesh.expenseflow.entity.User;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService=userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> registerUser(@Valid @RequestBody UserRequestDTO request){

       UserResponseDTO response = userService.registerUser(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginRequestDTO request){


        return ResponseEntity.ok(userService.login(request));
    }
}
