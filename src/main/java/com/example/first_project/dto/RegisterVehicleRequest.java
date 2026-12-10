package com.example.first_project.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record RegisterVehicleRequest(
        @NotBlank(message = "Dealership id should not be blank")
        String dealershipId,

         @NotBlank(message = "Customer id should not be blank")
         String customerId,

        @NotBlank(message = "VIN is required")
        @Pattern(
                regexp = "^[A-HJ-NPR-Za-hj-npr-z0-9]{17}$",
                message = "Invalid VIN: must be exactly 17 alphanumeric characters and cannot contain I, O, or Q"
        )
        String vin,

         @NotBlank(message = "make is required")
         String make,

         @NotBlank(message = "model is required")
         String model,

          @Min(value = 1950,message = "Year must be 1950 or greater")
          @Max(value = 2026,message = "Year must be 2026 or lesser")
          int year,//manufacturing year

        @Min(value = 0,message = "current mileage cant be negative")
         double currentMileageKm
) {}
