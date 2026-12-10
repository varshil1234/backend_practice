package com.example.first_project.entities;


import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
@Data
public class Vehicle extends BaseAuditableDocument{

    @Id
    private String id;
    private String dealershipId;
    private String customerId;
    private String vin;
    private String make;
    private String model;
    private int year;//manufacturing year

    public Vehicle(String dealershipId, String customerId, String vin, String make, String model, int year, double currentMileageKm) {
        this.dealershipId = dealershipId;
        this.customerId = customerId;
        this.vin = vin;
        this.make = make;
        this.model = model;
        this.year = year;
        this.currentMileageKm = currentMileageKm;
    }

    private double currentMileageKm;




}
