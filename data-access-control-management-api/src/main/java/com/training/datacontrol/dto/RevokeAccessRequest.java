package com.training.datacontrol.dto;

import jakarta.validation.constraints.NotBlank;

public record RevokeAccessRequest(@NotBlank String userId, @NotBlank String datasetId) {}
