package org.example.dtos.requests;

import lombok.Data;
import org.example.data.models.Destination;
import org.example.data.models.Passenger;
import org.example.data.models.Vehicle;

import java.time.LocalDateTime;

@Data
public class BookTicketRequest {
    private String passengerName;
    private String passengerPhone;
    private String gender;
    private String passengerDestination;
    private String vehicleType;
    private String takeOffPark;
    private String seatNumber;
}



