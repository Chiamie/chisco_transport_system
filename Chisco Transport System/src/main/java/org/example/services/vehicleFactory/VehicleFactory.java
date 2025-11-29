package org.example.services.vehicleFactory;

import org.example.data.models.Seat;
import org.example.data.models.Vehicle;
import org.example.data.models.VehicleType;

public class VehicleFactory {

    public static Vehicle createVehicle(VehicleType vehicleType){
        Vehicle vehicle = new Vehicle();
        vehicle.setVehicleType(vehicleType);
        vehicle.setSeats(new Seat[vehicleType.getNumberOfSeats()]);
        initializeSeatsFor(vehicle);
        return vehicle;
    }

    private static void initializeSeatsFor( Vehicle vehicle) {
        for(int index = 0; index < vehicle.getSeats().length; index++){
            Seat seat = new Seat();
            seat.setSeatNumber(String.valueOf(index + 1));
            seat.setAvailable(true);
            vehicle.getSeats()[index] = seat;
        }
    }


}
