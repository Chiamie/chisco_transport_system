package org.example.dtos.requests;

import lombok.Data;

@Data
public class AssignRouteRequest {
    String vehicleId;
    String destination;
    String takeOffPark;
}
