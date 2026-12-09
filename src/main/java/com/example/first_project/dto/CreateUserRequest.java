package com.example.first_project.dto;

import com.example.first_project.entities.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateUserRequest(

        @NotBlank(message = "Dealership id is required")
        String dealershipId,
        @NotBlank(message = "Full name is required")
        String fullName,
        @NotBlank(message="Email is required")
        @Email(message = "Must be a valid email address")
        String email,

        @NotBlank(message="Password is required")
        @Size(min=8,message="Password must be of 8 characters")
        String password,

        @NotNull(message = "Role is required")
        Role role
) {}
