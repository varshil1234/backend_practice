package com.example.first_project.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record UpdateMileageRequest(
        @NotNull(message = "New Mileage is required")
        @Min(value = 0,message = "Mileage cannot be negative")
        Long newMileageKm
) {}
