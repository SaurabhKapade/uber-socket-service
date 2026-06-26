package com.example.SocketService.DTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;

import java.util.List;

@Builder
@AllArgsConstructor
@Data
public class RideRequestDTO {
    private Double pickUpLocationLattitude;
    private Double pickUpLocationLongitude;
    private Double dropoffLocationLattitude;
    private Double dropoffLocationLongitude;
    private Integer bookingId;
    private List<Integer> driverIds;
}
