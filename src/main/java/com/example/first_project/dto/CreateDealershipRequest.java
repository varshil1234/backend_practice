package com.example.first_project.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateDealershipRequest(
        @NotBlank(message="Dealership Code is required")
        @Size(min=3,max=20,message="Code must be between 3 and 20 characters")
        String code,

         @NotBlank(message="Name must not be blank")
         String name,

         @Min(value=1,message = "Minimum 1 service bay is required")
         int totalServiceBays,

         @NotBlank(message = "City is required")
         String city

) {}
