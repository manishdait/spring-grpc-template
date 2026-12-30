# spring-grpc-template

This project demonstrates using Protocol Buffers (Protobuf) and SpringBoot.


## Project Structure
- `proto`: Contains the `.proto` definitions and generates Java classes for both server and client. 
- `telemetry-server`: The gRPC server that receives vehicle data and handles real-time subscriptions.
- `telemetry-client`: A simulated vehicle application that request and listens for server-side streams.

## Getting Started

1. Build and Generate Code
```bash
./mvnw clean install
```

2. Run the Telemetry Server
```bash
./mvnw spring-boot:run -pl telemetry-server
```

3. Run the Telemetry Client
```bash
./mvnw spring-boot:run -pl telemetry-client
```
