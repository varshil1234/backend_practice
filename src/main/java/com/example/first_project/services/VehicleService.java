package com.example.first_project.services;

import com.example.first_project.dto.RegisterVehicleRequest;
import com.example.first_project.dto.VehicleResponse;
import com.example.first_project.entities.Role;
import com.example.first_project.entities.User;
import com.example.first_project.entities.Vehicle;
import com.example.first_project.exception.DuplicateResourceException;
import com.example.first_project.exception.ResourceNotFoundException;
import com.example.first_project.repo.DealershipRepo;
import com.example.first_project.repo.UserRepo;
import com.example.first_project.repo.VehicleRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {


    private VehicleRepo vehicleRepo;
    private UserRepo userRepo;
    private DealershipRepo dealershipRepo;

    VehicleService(VehicleRepo vehicleRepo,UserRepo userRepo,DealershipRepo dealershipRepo){
        this.vehicleRepo=vehicleRepo;
        this.userRepo=userRepo;
        this.dealershipRepo=dealershipRepo;
    }

    public VehicleResponse createVehicle(RegisterVehicleRequest vehicleRequest){
        if(!dealershipRepo.existsById(vehicleRequest.dealershipId())){
            throw new ResourceNotFoundException("Dealership Id "+vehicleRequest.dealershipId()+" not found");
        }
        if(!userRepo.existsById(vehicleRequest.customerId())){
            throw new ResourceNotFoundException("Customer Id "+vehicleRequest.customerId()+" not found");
        }
        User u=userRepo.findById(vehicleRequest.customerId()).orElse(null);
        if(u.getRole()!= Role.CUSTOMER){
            throw new IllegalArgumentException("You cant create this as you are not a customer");
        }

        String normalizedVin=vehicleRequest.vin().trim().toUpperCase();
        if(vehicleRepo.existsByDealershipIdAndVin(vehicleRequest.dealershipId(),normalizedVin)){
            throw new DuplicateResourceException("The vehicle with current Vin already exists");
        }

        Vehicle new_vehicle=new Vehicle(vehicleRequest.dealershipId(),vehicleRequest.customerId(),normalizedVin,vehicleRequest.make(),vehicleRequest.model(),vehicleRequest.year(),vehicleRequest.currentMileageKm());
        this.vehicleRepo.save(new_vehicle);
        return toResponse(new_vehicle);
    }

    public VehicleResponse toResponse(Vehicle v){
        return new VehicleResponse(v.getId(),v.getDealershipId(),v.getCustomerId(),v.getVin(),v.getMake(),v.getModel(),v.getYear(),v.getCurrentMileageKm(),v.getCreatedAt());
    }

    public VehicleResponse getVehicleByVin(String dealershipId,String Vin){
        if(!dealershipRepo.existsById(dealershipId)){
            throw  new ResourceNotFoundException("Dealership Id "+dealershipId+" doesnt  exist");
        }
        String normalizedVin=Vin.trim().toUpperCase();
        if(!vehicleRepo.existsByDealershipIdAndVin(dealershipId,normalizedVin)){
            throw new ResourceNotFoundException("Vehicle not found");
        }
        Vehicle v=vehicleRepo.findByDealershipIdAndVin(dealershipId,normalizedVin);
        return toResponse(v);
    }

    public List<VehicleResponse> getVehicleByCustomer(String customerId){
        if(userRepo.findById(customerId).orElse(null)==null){
            throw new ResourceNotFoundException("Customer Doesnt exxists");
        }
        User u=userRepo.findById(customerId).orElse(null);
        if(u.getRole()!=Role.CUSTOMER){
            throw new IllegalArgumentException("The given id is not of customer");
        }
        List<Vehicle>result=vehicleRepo.findByCustomerId(customerId);
        return result.stream().map(this::toResponse).toList();
    }
}
