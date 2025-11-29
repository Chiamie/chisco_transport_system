package org.example.data.models;

import lombok.Getter;

@Getter
public enum VehicleType {
    BUS("bus", 16),
    SIENNA("sienna", 5),
    COASTER("coaster", 20);

    private final String typeOfVehicle;
    private final int numberOfSeats;

    VehicleType(String typeOfVehicle, int numberOfSeats) {
        this.typeOfVehicle = typeOfVehicle;
        this.numberOfSeats = numberOfSeats;
    }

}
