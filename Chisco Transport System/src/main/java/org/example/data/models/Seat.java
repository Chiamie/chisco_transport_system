package org.example.data.models;


import lombok.Data;

@Data
public class Seat {
    String seatNumber;
    Passenger passenger;
    boolean isAvailable;
    String id;

    @Override
    public String toString() {
        return seatNumber + ": " + getAvailiabilityStatus();
    }


    public String getAvailiabilityStatus() {
        if(isAvailable) {
            return "Available";
        }
        return "Unavailable";
    }
}
