package com.training.datacontrol.dto;

import jakarta.validation.constraints.NotBlank;

public record AssignAccessRequest(@NotBlank String userId, @NotBlank String datasetId) {}
