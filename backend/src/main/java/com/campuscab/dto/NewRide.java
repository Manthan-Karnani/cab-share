package com.campuscab.dto;

import jakarta.validation.constraints.*;
import java.time.Instant;

public record NewRide(
  @NotBlank @Size(max = 100) String destination,
  @Size(min = 1, max = 100) String origin,
  @NotNull Instant flightAt,
  Instant pickupAt,
  @NotNull @Min(2) @Max(8) Integer capacity,
  @Size(max = 300) String notes
) {}
