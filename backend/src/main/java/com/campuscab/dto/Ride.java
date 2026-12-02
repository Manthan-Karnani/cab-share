package com.campuscab.dto;

import java.time.Instant;
import java.util.List;

public record Ride(
  long id,
  Student creator,
  String destination,
  String origin,
  Instant flightAt,
  Instant pickupAt,
  int capacity,
  String notes,
  String status,
  int occupied,
  List<Student> members,
  String myRequestStatus
) {
  public Instant availableUntil() {
    return pickupAt == null ? flightAt : pickupAt;
  }
}
