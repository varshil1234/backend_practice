package com.example.first_project.dto;

import java.time.Instant;

public record VehicleResponse(
String id,
String dealershipId,
String customerId,
String vin,
String make,
String model,
int year,
double currentMileageKm,
Instant createdAt

) {
    public VehicleResponse(String id, String dealershipId, String customerId, String vin, String make, String model, int year, double currentMileageKm, Instant createdAt) {
        this.id = id;
        this.dealershipId = dealershipId;
        this.customerId = customerId;
        this.vin = vin;
        this.make = make;
        this.model = model;
        this.year = year;
        this.currentMileageKm = currentMileageKm;
        this.createdAt = createdAt;
    }
}
