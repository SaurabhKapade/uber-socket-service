package com.example.SocketService.DTOs;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RideAcceptanceDTO {
    private Integer driverId;
    private Integer bookingId;
}
