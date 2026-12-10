package com.example.first_project.controllers;


import com.example.first_project.dto.RegisterVehicleRequest;
import com.example.first_project.dto.VehicleResponse;
import com.example.first_project.entities.Vehicle;
import com.example.first_project.services.VehicleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/vehicles")
public class VehicleController {

    VehicleService vehicleService;
    VehicleController(VehicleService vehicleService){
        this.vehicleService=vehicleService;
    }

    @PostMapping
    public ResponseEntity<VehicleResponse> createVehicle(@Valid @RequestBody RegisterVehicleRequest vehicleRequest){
        VehicleResponse vehicle=this.vehicleService.createVehicle(vehicleRequest);
        return new ResponseEntity<>(vehicle, HttpStatus.CREATED);
    }

    @GetMapping("/vin/{vin}")
    public ResponseEntity<VehicleResponse>getVehicleByVin(@RequestParam String dealershipId,@PathVariable String vin){
        VehicleResponse vehicle=this.vehicleService.getVehicleByVin(dealershipId,vin);
        return new ResponseEntity<>(vehicle,HttpStatus.OK);
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<VehicleResponse>>getVehicleByCustomerId(@PathVariable String customerId){
        List<VehicleResponse>vehicles=this.vehicleService.getVehicleByCustomer(customerId);
        return new ResponseEntity<>(vehicles,HttpStatus.OK);
    }
}
