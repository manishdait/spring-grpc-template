package org.example;

import org.example.proto.TelemetryServiceGrpc;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.grpc.client.GrpcChannelFactory;

@Configuration
public class GrpcClientConfig {
  @Bean
  TelemetryServiceGrpc.TelemetryServiceBlockingStub telemetryServiceBlockingStub(GrpcChannelFactory factory) {
    return TelemetryServiceGrpc.newBlockingStub(factory.createChannel("local"));
  }

  @Bean
  TelemetryServiceGrpc.TelemetryServiceStub telemetryServiceStub(GrpcChannelFactory factory) {
    return TelemetryServiceGrpc.newStub(factory.createChannel("local"));
  }
}
