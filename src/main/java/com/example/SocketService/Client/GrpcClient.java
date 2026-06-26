package com.example.SocketService.Client;


import com.example.Uber.RideAcceptanceRequest;
import com.example.Uber.RideAcceptanceResponse;
import com.example.Uber.RideServiceGrpc;
import com.example.Uber.RideServiceGrpc.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class GrpcClient {

    @Value("${grpc.server.port:9090}")
    private int gRPCServerPort;

    @Value("${grpc.server.host:localhost}")
    private String gRPCServerHost;

    private ManagedChannel channel;

    private RideServiceBlockingStub rideServiceBlockingStub;

    @PostConstruct
    public void init(){
        channel = ManagedChannelBuilder.forAddress(gRPCServerHost,gRPCServerPort)
                .usePlaintext()
                .build();

        rideServiceBlockingStub = RideServiceGrpc.newBlockingStub(channel);
    }

    public Boolean acceptRide(Integer bookingId,Integer driverId){
        RideAcceptanceRequest request = RideAcceptanceRequest.newBuilder()
                .setBookingId(bookingId)
                .setDriverId(driverId)
                .build();
        RideAcceptanceResponse response = rideServiceBlockingStub.acceptRide(request); //gRPC Call
        return response.getSuccess();
    }
}
