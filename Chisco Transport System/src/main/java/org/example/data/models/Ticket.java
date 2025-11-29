package org.example.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;

@Data
public class Ticket {
    @Id
    private String id;
    private Passenger passenger;
    private double fare;
    private boolean paid;
    private Destination destination;
    private Vehicle vehicle;
    private String takeOffPark;
    private LocalDateTime dateOfBooking = LocalDateTime.now();
    private LocalDateTime takeOffDate;

    public String hasPaid() {
        if (paid) return "Yes";
        return "No";
    }
}
