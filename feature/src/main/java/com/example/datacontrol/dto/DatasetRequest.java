package com.example.datacontrol.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
public record DatasetRequest(@NotBlank @Size(max=120) String name,@Size(max=1000) String description,@Size(max=300) String source) {}
