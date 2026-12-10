package com.example.first_project.dto;

import com.example.first_project.entities.AppointmentStatus;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.websocket.OnOpen;

import java.time.Instant;

public record BookAppointmentRequest(
        @NotBlank(message = "dealershipId is required")
        String dealershipId,
        @NotBlank(message = "customerId is required")
        String customerId,
        @NotBlank(message = "vehicleId is required")
        String vehicleId,
        @NotBlank(message = "define the service type")
        String serviceType,
        @NotNull(message = "define the scheduled start")
        @Future(message = "scheduled start must be some future time")
        Instant scheduledStart,
        String customerNotes
)
{}
