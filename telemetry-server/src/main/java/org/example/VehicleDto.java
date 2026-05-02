package org.example;

public record VehicleDto(
  String id,
  float latitude,
  float longitude,
  String powerSource,
  int batteryLevel
) {
}
