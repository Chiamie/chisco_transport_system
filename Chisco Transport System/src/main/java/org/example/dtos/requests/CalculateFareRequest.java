package org.example.dtos.requests;

import lombok.Data;

@Data
public class CalculateFareRequest {
    String takeOffPark;
    String destination;
//    String dateOfDeparture;
}
