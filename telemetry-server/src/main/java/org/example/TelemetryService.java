package org.example;

import io.grpc.Context;
import io.grpc.stub.StreamObserver;
import org.example.proto.TelemetryRequest;
import org.example.proto.TelemetryResponse;
import org.example.proto.TelemetryServiceGrpc;
import org.springframework.grpc.server.service.GrpcService;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ForkJoinPool;

@GrpcService
public class TelemetryService extends TelemetryServiceGrpc.TelemetryServiceImplBase {
  private final Map<String,StreamObserver<TelemetryResponse>> activeObserver = new HashMap<>();

  @Override
  public void getVehicleStatus(TelemetryRequest request, StreamObserver<TelemetryResponse> responseObserver) {
    TelemetryResponse response = TelemetryResponse.newBuilder()
      .setVehicleId("MOCK-101")
      .setLatitude(100.23f)
      .setLongitude(103.4f)
      .setMessage("Mock vehicle status for unary call")
      .build();

    responseObserver.onNext(response);
    responseObserver.onCompleted();
  }

  @Override
  public void listenVehicleStatus(TelemetryRequest request, StreamObserver<TelemetryResponse> responseObserver) {
    String vehicleId = request.getVehicleId();
    activeObserver.put(vehicleId, responseObserver);

    Context.current().withCancellation().addListener(context -> {
      activeObserver.remove(vehicleId);
    }, ForkJoinPool.commonPool());
  }

  public void updateStatus(VehicleDto request) {
    String vehicleId = request.id();

    if (activeObserver.containsKey(vehicleId)) {
      StreamObserver<TelemetryResponse> observer = activeObserver.get(vehicleId);

      TelemetryResponse update = TelemetryResponse.newBuilder()
        .setVehicleId(vehicleId)
        .setLatitude(request.latitude())
        .setLongitude(request.longitude())
        .setMessage("Vehicle telemetry updated by the RestAPI")
        .build();

      observer.onNext(update);
    }
    }
}
