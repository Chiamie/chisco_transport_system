package org.example.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.List;

@Data
public class Vehicle {
    @Id
    private String id;
    private String name;
    private String model;
    private String color;
    private String year;
    private VehicleType vehicleType;
    private Seat[] seats;
    private List<Ticket> tickets;
    private Destination destination;
    private Route route;
    private Driver driver;
    private boolean available = true;
}
