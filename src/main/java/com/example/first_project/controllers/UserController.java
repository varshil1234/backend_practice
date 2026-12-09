package com.example.first_project.controllers;


import com.example.first_project.dto.CreateUserRequest;
import com.example.first_project.dto.UserResponse;
import com.example.first_project.entities.Role;
import com.example.first_project.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private UserService userService;
    UserController(UserService userService){
        this.userService=userService;
    }

    @PostMapping
    public ResponseEntity<UserResponse>createUser(@RequestBody CreateUserRequest userRequest){
        UserResponse userResponse=this.userService.createUser(userRequest);
        return new ResponseEntity<>(userResponse, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> getUsers(@RequestParam String dealershipId, @RequestParam(required = false) Role role){
        return new ResponseEntity<>(this.userService.getUsersByDealership(dealershipId,role),HttpStatus.OK);
    }
}
