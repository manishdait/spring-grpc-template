package org.example;

import org.example.proto.VehicleStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class TelemetryController {
  final TelemetryService telemetryService;

  public TelemetryController(TelemetryService telemetryService) {
    this.telemetryService = telemetryService;
  }

  @PostMapping(value = "/telemetry")
  public ResponseEntity<String> handleProto(@RequestBody VehicleDto request) {
    telemetryService.updateStatus(request);
    return ResponseEntity.ok("Status updated for vehicleId: " + request.id());
  }
}
