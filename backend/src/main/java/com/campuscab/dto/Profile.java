package com.campuscab.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record Profile(
  @NotBlank @Size(max = 80) String name,
  @NotBlank @Size(max = 30) String blockNumber
) {}
