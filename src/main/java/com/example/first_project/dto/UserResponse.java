package com.example.first_project.dto;

import com.example.first_project.entities.Role;

import java.time.Instant;

public record UserResponse(
        String id,
        String dealershipId,
        String fullName,
        String email,
        Role role,
        boolean active,
        Instant createdAt
) {}
