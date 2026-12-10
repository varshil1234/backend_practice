package com.example.first_project.dto;

import com.example.first_project.entities.AppointmentStatus;

import java.time.Instant;

public record AppointmentResponse(
        String id,
        String dealershipId,
        String customerId,
        String vehicleId,
        String serviceType,
        Instant scheduledStart,
        AppointmentStatus status,
        String notes,
        Instant createdAt
) {
    public AppointmentResponse(String id, String dealershipId, String customerId, String vehicleId, String serviceType, Instant scheduledStart, AppointmentStatus status, String notes, Instant createdAt) {
        this.id = id;
        this.dealershipId = dealershipId;
        this.customerId = customerId;
        this.vehicleId = vehicleId;
        this.serviceType = serviceType;
        this.scheduledStart = scheduledStart;
        this.status = status;
        this.notes = notes;
        this.createdAt = createdAt;
    }
}
