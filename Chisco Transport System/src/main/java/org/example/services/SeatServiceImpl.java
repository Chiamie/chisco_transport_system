package org.example.services;

import org.example.data.models.*;
import org.example.data.repositories.ParkRepository;
import org.example.data.repositories.VehicleRepository;
import org.example.dtos.requests.BookTicketRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

@Service
public class SeatServiceImpl {
    @Autowired
    private VehicleRepository vehicles;

    @Autowired
    private ParkRepository parks;


    public Seat[] displayAvailableSeatsFor(BookTicketRequest request) {
        Park park = getPark(request);
        List<Vehicle> vehiclesInPark = getVehiclesIn(park, request);
        String vehicleId = getVehicleId(vehiclesInPark, request);
        Seat[] seats = getAvailableSeatsIn(vehicleId);
        return seats;
    }


    private Park getPark(BookTicketRequest request) {
        for (Park park : parks.findAll()) {
            if (park.getName().equals(request.getTakeOffPark())) {
                return park;
            }
        }
        return null;
    }

    private List<Vehicle> getVehiclesIn(Park park, BookTicketRequest request) {
        Map<Destination, List<Vehicle>> vehiclesInPark = park.getVehiclesByDestination();
        return vehiclesInPark.get(Destination.valueOf(request.getPassengerDestination().toUpperCase()));
    }

    private String getVehicleId(List<Vehicle> vehiclesInPark, BookTicketRequest request) {
        for (Vehicle vehicle : vehiclesInPark) {
            if(vehicle.isAvailable() &&
                 (vehicle.getVehicleType().equals(VehicleType.valueOf(request.getVehicleType().toUpperCase()))))
                    return vehicle.getId();
            throw new IllegalArgumentException("Vehicle Type " + request.getVehicleType() + " is not available");
        }
        throw new IllegalArgumentException("No available vehicles in this park");
    }


    private Seat[] getAvailableSeatsIn(String vehicleId){
        Optional<Vehicle> vehicle = vehicles.findById(vehicleId);
        if(vehicle.isEmpty())
            throw new IllegalArgumentException("Vehicle Not Found");
        return vehicle.get().getSeats();
    }

}
