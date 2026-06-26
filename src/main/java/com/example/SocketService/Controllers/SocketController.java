package com.example.SocketService.Controllers;

import com.example.SocketService.Client.GrpcClient;
import com.example.SocketService.DTOs.RideAcceptanceDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;

@Slf4j
@Controller
@RequiredArgsConstructor
public class SocketController {
    private final GrpcClient grpcClient;
    @MessageMapping("/ride-accptance")
    public void receiveRideAcceptance(RideAcceptanceDTO rideAcceptanceDTO){
      // todo here
        try{
            boolean success = grpcClient.acceptRide(rideAcceptanceDTO.getBookingId(), rideAcceptanceDTO.getDriverId());
            if(success){
                log.info("Ride acceptance successful: driverId={}, bookingId={}",
                        rideAcceptanceDTO.getDriverId(), rideAcceptanceDTO.getBookingId());
            }else{
                log.error("Ride acceptance failed: driverId={}, bookingId={}",
                        rideAcceptanceDTO.getDriverId(), rideAcceptanceDTO.getBookingId());
            }
        } catch (Exception e) {
            log.error("Error processing ride acceptance: driverId={}, bookingId={}",
                    rideAcceptanceDTO.getDriverId(), rideAcceptanceDTO.getBookingId(), e);
        }
    };
}
