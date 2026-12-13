package com.example.datacontrol.dto;
import com.example.datacontrol.model.Role;
public record AuthResponse(String token,String tokenType,String userId,String name,String email,Role role) {}
