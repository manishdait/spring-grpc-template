package org.example;

import io.grpc.stub.StreamObserver;
import org.example.proto.TelemetryRequest;
import org.example.proto.TelemetryResponse;
import org.example.proto.TelemetryServiceGrpc;
import org.springframework.stereotype.Service;

@Service
public class TelemetryService {
  private final TelemetryServiceGrpc.TelemetryServiceBlockingStub telemetryServiceBlockingStub;
  private final TelemetryServiceGrpc.TelemetryServiceStub telemetryServiceStub;

  public TelemetryService(
    TelemetryServiceGrpc.TelemetryServiceBlockingStub telemetryServiceBlockingStub,
    TelemetryServiceGrpc.TelemetryServiceStub telemetryServiceStub
  ) {
    this.telemetryServiceBlockingStub = telemetryServiceBlockingStub;
    this.telemetryServiceStub = telemetryServiceStub;
  }

  public void requestVehicleStatus(String vehicleId) {
    TelemetryRequest request = TelemetryRequest.newBuilder()
      .setVehicleId(vehicleId)
      .build();

    TelemetryResponse response = telemetryServiceBlockingStub.getVehicleStatus(request);
    System.out.println(response);
  }

  public void listenVehicleStatus(String vehicleId) {
    TelemetryRequest request = TelemetryRequest.newBuilder()
      .setVehicleId(vehicleId)
      .build();

    telemetryServiceStub.listenVehicleStatus(request, new StreamObserver<TelemetryResponse>() {
      @Override
      public void onNext(TelemetryResponse value) {
        System.out.println(value);
      }

      @Override
      public void onError(Throwable t) {
        System.out.println(t.getMessage());
      }

      @Override
      public void onCompleted() {
        System.out.println("Server streaming completed...");
      }
    });
  }
}
