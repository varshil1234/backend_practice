package com.example.first_project.services;


import com.example.first_project.dto.CreateDealershipRequest;
import com.example.first_project.dto.DealershipResponse;
import com.example.first_project.entities.Dealership;
import com.example.first_project.exception.DuplicateResourceException;
import com.example.first_project.exception.ResourceNotFoundException;
import com.example.first_project.repo.DealershipRepo;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class DealershipService {

    private DealershipRepo dealershipRepo;

    DealershipService(DealershipRepo dealershipRepo){
        this.dealershipRepo=dealershipRepo;
    }

    public DealershipResponse createDealership(CreateDealershipRequest request){
        String normalizedCode=request.code().trim().toUpperCase();
        if(dealershipRepo.existsByCode(normalizedCode)){
            throw new DuplicateResourceException("Dealership with code "+normalizedCode+" already exists");
        }
        Dealership dealership=new Dealership(normalizedCode,request.name().trim(),request.city().trim(),request.totalServiceBays());
        Dealership saved=this.dealershipRepo.save(dealership);
        return toResponse(saved);
    }

    public DealershipResponse getDealershipById(String id){
        Dealership dealership=this.dealershipRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Dealership not found with id "+id));
        return toResponse(dealership);
    }

    private DealershipResponse toResponse(Dealership d){
        return new DealershipResponse(d.getId(),d.getCode(),d.getName(),d.getCity(),d.getTotalServiceBays(),d.isActive(),d.getCreatedAt());
    }

}
