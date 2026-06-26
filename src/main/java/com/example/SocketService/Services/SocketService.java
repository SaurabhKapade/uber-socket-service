package com.example.SocketService.Services;

import com.example.SocketService.DTOs.DriverNotificationDTO;
import com.example.SocketService.DTOs.RideRequestDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SocketService {
    private final SimpMessagingTemplate messagingTemplate;

    public void notifyDriversForNewRide(RideRequestDTO rideRequestDTO){
        DriverNotificationDTO driverNotificationDTO = DriverNotificationDTO.builder()
                .pickUpLocationLattitude(rideRequestDTO.getPickUpLocationLattitude())
                .pickUpLocationLongitude(rideRequestDTO.getPickUpLocationLongitude())
                .dropoffLocationLattitude(rideRequestDTO.getDropoffLocationLattitude())
                .dropoffLocationLongitude(rideRequestDTO.getDropoffLocationLongitude())
                .bookingId(rideRequestDTO.getBookingId())
                .build();
        for(Integer driverId : rideRequestDTO.getDriverIds()){
            messagingTemplate.convertAndSend("/topic/new-ride",driverNotificationDTO);
        }
    }
}
