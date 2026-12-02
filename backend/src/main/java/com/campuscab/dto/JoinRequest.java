package com.campuscab.dto;

import java.time.Instant;

public record JoinRequest(
  long id,
  long rideId,
  Student student,
  String status,
  String destination,
  String origin,
  Instant flightAt,
  Instant pickupAt,
  boolean incoming,
  Ride ride
) {}
