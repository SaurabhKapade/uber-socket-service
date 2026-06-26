package com.example.SocketService.Services;

import com.example.SocketService.DTOs.RideRequestDTO;
import com.example.Uber.RideNotificationRequest;
import com.example.Uber.RideNotificationResponse;
import com.example.Uber.RideNotificationServiceGrpc;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RideNotificationService extends RideNotificationServiceGrpc.RideNotificationServiceImplBase {
    private final SocketService socketService;

    public void notifyDriversForNewRide(RideNotificationRequest req, StreamObserver<RideNotificationResponse> response){
        RideRequestDTO rideRequestDTO = RideRequestDTO.builder()
                .pickUpLocationLattitude(req.getPickUpLocationLattitude())
                .pickUpLocationLongitude(req.getPickUpLocationLongitude())
                .dropoffLocationLattitude(req.getDropoffLocationLattitude())
                .dropoffLocationLongitude(req.getDropoffLocationLongitude())
                .bookingId(req.getBookingId())
                .driverIds(req.getDriverIdsList())
                .build();
        socketService.notifyDriversForNewRide(rideRequestDTO);
        response.onNext(RideNotificationResponse.newBuilder().setSuccess(true).build());
        response.onCompleted();
    }
}
