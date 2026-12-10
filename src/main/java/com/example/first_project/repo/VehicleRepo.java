package com.example.first_project.repo;

import com.example.first_project.entities.Vehicle;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface VehicleRepo extends MongoRepository<Vehicle,String> {

    boolean existsByDealershipIdAndVin(String dealershipId,String Vin);
    Vehicle findByDealershipIdAndVin(String dealershipId,String Vin);
    List<Vehicle> findByCustomerId(String customerId);
}
