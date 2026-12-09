package com.example.first_project.services;


import com.example.first_project.dto.CreateUserRequest;
import com.example.first_project.dto.UserResponse;
import com.example.first_project.entities.Dealership;
import com.example.first_project.entities.Role;
import com.example.first_project.entities.User;
import com.example.first_project.exception.DuplicateResourceException;
import com.example.first_project.exception.ResourceNotFoundException;
import com.example.first_project.repo.DealershipRepo;
import com.example.first_project.repo.UserRepo;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private UserRepo userRepo;
    private DealershipRepo dealershipRepo;
    public PasswordEncoder passwordEncoder;
    UserService(UserRepo userRepo,DealershipRepo dealershipRepo,PasswordEncoder passwordEncoder){
        this.userRepo=userRepo;
        this.passwordEncoder=passwordEncoder;
        this.dealershipRepo=dealershipRepo;
    }

    public UserResponse createUser(CreateUserRequest request){
        if(!dealershipRepo.existsById(request.dealershipId())){
            throw new ResourceNotFoundException("Dealership with id "+request.dealershipId()+" is not present");

        }
        if(userRepo.existsByDealershipIdAndEmail(request.dealershipId(),request.email())){
            throw new DuplicateResourceException("User with this email already exists");
        }
        String hashedPassword=passwordEncoder.encode(request.password());
        User u=new User(request.dealershipId(),request.fullName(),request.email(),hashedPassword,request.role());
        User saved=this.userRepo.save(u);
        return toResponse(saved);

    }

    public List<UserResponse> getUsersByDealership(String dealershipId, Role role){
        if(!this.dealershipRepo.existsById(dealershipId)){
            throw new ResourceNotFoundException("The inputted dealership doesnt exists");
        }
        List<User> users=(role!=null)?this.userRepo.findByDealershipIdAndRole(dealershipId,role):this.userRepo.findByDealershipId(dealershipId);
        return users.stream().map(this::toResponse).toList();
    }

    private UserResponse toResponse(User u){
        return new UserResponse(u.getId(),u.getDealershipId(),u.getFullName(),u.getEmail(),u.getRole(),u.isActive(),u.getCreatedAt());
    }
}
