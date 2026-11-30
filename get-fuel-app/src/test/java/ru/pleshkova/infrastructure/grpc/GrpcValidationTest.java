package ru.pleshkova.infrastructure.grpc;

import get_fuel_service.api.request.VehicleRequest;
import get_fuel_service.api.request.FuelRequest;
import build.buf.protovalidate.ValidatorFactory;
import get_fuel_service.api.response.VehicleResponse;
import get_fuel_service.api.service.FuelServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.Server;
import io.grpc.ServerInterceptors;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import io.grpc.netty.NettyChannelBuilder;
import io.grpc.netty.NettyServerBuilder;
import io.grpc.stub.StreamObserver;
import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicBoolean;

import static org.junit.jupiter.api.Assertions.*;

class GrpcValidationTest {
    @Test
    void validatesFuelAndOptionalIdentifiers() throws Exception {
        var validator = ValidatorFactory.newBuilder().build();
        var fuel = FuelRequest.CreateFuelRequest.newBuilder()
                .setVehicleInternalId("f34f6a9a-c462-4ef4-847b-90bb88d4933e")
                .setLitres(0.001f).setMileage(0.001f);
        assertTrue(validator.validate(fuel.build()).isSuccess());
        assertFalse(validator.validate(fuel.clone().setLitres(0).build()).isSuccess());
        assertFalse(validator.validate(fuel.clone().setMileage(0).build()).isSuccess());
        assertFalse(validator.validate(fuel.clone().setVehicleInternalId("invalid").build()).isSuccess());
        assertTrue(validator.validate(VehicleRequest.GetVehicleRequest.getDefaultInstance()).isSuccess());
        assertFalse(validator.validate(VehicleRequest.GetVehicleRequest.newBuilder().setVin("").build()).isSuccess());
        assertFalse(validator.validate(FuelRequest.GetFuelRequest.newBuilder().setFuelInternalId("invalid").build()).isSuccess());
    }

    @Test
    void validatesProtoRulesBeforeCallingService() throws Exception {
        AtomicBoolean called = new AtomicBoolean();
        var service = new FuelServiceGrpc.FuelServiceImplBase() {
            @Override
            public void createVehicle(VehicleRequest.CreateVehicleRequest request,
                                      StreamObserver<VehicleResponse.CreateVehicleResponse> observer) {
                called.set(true);
                observer.onNext(VehicleResponse.CreateVehicleResponse.getDefaultInstance());
                observer.onCompleted();
            }
        };
        Server server = NettyServerBuilder.forPort(0)
                .addService(ServerInterceptors.intercept(service,
                        new GrpcValidationConfiguration().validatingServerInterceptor()))
                .build().start();
        ManagedChannel channel = NettyChannelBuilder.forAddress("localhost", server.getPort()).usePlaintext().build();
        try {
            var client = FuelServiceGrpc.newBlockingStub(channel);
            var error = assertThrows(StatusRuntimeException.class,
                    () -> client.createVehicle(VehicleRequest.CreateVehicleRequest.getDefaultInstance()));
            assertEquals(Status.Code.INVALID_ARGUMENT, error.getStatus().getCode());
            assertFalse(called.get());
            client.createVehicle(VehicleRequest.CreateVehicleRequest.newBuilder().setVin("valid-vin").build());
            assertTrue(called.get());
        } finally {
            channel.shutdownNow();
            server.shutdownNow();
        }
    }
}
