package org.example.dtos.responses;

import lombok.Data;

@Data
public class CalculateFareResponse {
    String takeOffPark;
    String destination;
    String amountToPaid;
}
