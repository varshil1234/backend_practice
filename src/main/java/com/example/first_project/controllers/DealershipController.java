package com.example.first_project.controllers;


import com.example.first_project.dto.CreateDealershipRequest;
import com.example.first_project.dto.DealershipResponse;
import com.example.first_project.dto.UserResponse;
import com.example.first_project.entities.Role;
import com.example.first_project.services.DealershipService;
import com.example.first_project.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/dealerships")
public class DealershipController {

    private DealershipService dealershipService;
    private UserService userService;
    DealershipController(DealershipService dealershipService,UserService userService){
        this.dealershipService=dealershipService;
        this.userService=userService;

    }

    @PostMapping
    public ResponseEntity<DealershipResponse>create_dealership(CreateDealershipRequest dealershipRequest){
        DealershipResponse response=this.dealershipService.createDealership(dealershipRequest);
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }


    @GetMapping
    public ResponseEntity<DealershipResponse> get_dealership(@PathVariable String id){
        DealershipResponse response=this.dealershipService.getDealershipById(id);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }
}
