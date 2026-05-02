package org.example;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TelemetryClient {
  public static void main(String[] args) {
    SpringApplication.run(TelemetryClient.class, args);
  }

  @Bean
  CommandLineRunner commandLineRunner(final TelemetryService telemetryService) {
    return (args) -> {
      // telemetryService.requestVehicleStatus("101L");
      telemetryService.listenVehicleStatus("101L");
    };
  }
}
