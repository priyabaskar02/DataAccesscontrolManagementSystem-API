package com.training.datacontrol.dto;

public record AuthResponse(String token, String tokenType, String userId, String fullName,
                           String email, String role) {}
