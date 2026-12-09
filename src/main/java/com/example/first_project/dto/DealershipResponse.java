package com.example.first_project.dto;

import java.time.Instant;

public record DealershipResponse(
String id,
String code,
String name,
String city,
int totalServicebays,
boolean active,
Instant createdAt
) {
    public DealershipResponse(String id, String code, String name, String city, int totalServicebays, boolean active, Instant createdAt) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.city = city;
        this.totalServicebays = totalServicebays;
        this.active = active;
        this.createdAt = createdAt;
    }
}
