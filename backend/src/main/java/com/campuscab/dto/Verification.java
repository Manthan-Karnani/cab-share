package com.campuscab.dto;

import jakarta.validation.constraints.Pattern;

public record Verification(
  @Pattern(regexp = "[0-9]{6}", message = "Enter the six-digit code")
  String code
) {}
