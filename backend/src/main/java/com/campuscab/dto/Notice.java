package com.campuscab.dto;

import java.time.Instant;

public record Notice(
  long id,
  long rideId,
  String message,
  boolean read,
  Instant createdAt
) {}
