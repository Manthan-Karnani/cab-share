package com.campuscab.dto;

public record Student(long id, String phone, String name, String blockNumber) {
  public boolean complete() {
    return (
      name != null &&
      !name.isBlank() &&
      blockNumber != null &&
      !blockNumber.isBlank()
    );
  }
}
