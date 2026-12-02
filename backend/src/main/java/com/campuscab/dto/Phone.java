package com.campuscab.dto;

import jakarta.validation.constraints.Pattern;

public record Phone(
  @Pattern(
    regexp = "\\+[1-9][0-9]{7,14}",
    message = "Use an international phone number, for example +919876543210"
  )
  String phone
) {}
