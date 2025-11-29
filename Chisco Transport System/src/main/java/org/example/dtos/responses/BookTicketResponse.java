package org.example.dtos.responses;

import lombok.Data;
import org.example.data.models.Destination;
import org.example.data.models.Passenger;
import org.example.data.models.Vehicle;

import java.time.LocalDateTime;

@Data
public class BookTicketResponse {
    private String ticketId;
    private String passengerName;
    private String takeOffPark;
    private String destination;
    private String vehicleType;
    private double fare;
    private String dateOfBooking;

}
