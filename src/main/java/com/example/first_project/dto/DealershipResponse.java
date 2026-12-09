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
) {}
