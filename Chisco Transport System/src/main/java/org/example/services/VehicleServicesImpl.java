package org.example.services;

import org.example.data.models.Destination;
import org.example.data.models.Driver;
import org.example.data.models.Route;
import org.example.data.models.Vehicle;
import org.example.data.repositories.DriverRespository;
import org.example.data.repositories.RouteRepository;
import org.example.data.repositories.VehicleRepository;
import org.example.dtos.requests.AssignDriverRequest;
import org.example.dtos.requests.AssignRouteRequest;
import org.example.dtos.requests.RegisterVehicleRequest;
import org.example.dtos.responses.AssignDriverResponse;
import org.example.dtos.responses.AssignRouteResponse;
import org.example.dtos.responses.RegisterVehicleResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

import static org.example.utils.Mapper.*;

@Service
public class VehicleServicesImpl implements VehicleServices {
    @Autowired
    VehicleRepository vehicles;
    @Autowired
    DriverRespository drivers;
    @Autowired
    RouteRepository routes;

    public RegisterVehicleResponse registerVehicle(RegisterVehicleRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Request can't be null!");
        }
        Vehicle vehicle = map(request);
        Vehicle savedVehicle = vehicles.save(vehicle);
        return map(savedVehicle);
    }

    public AssignDriverResponse assignDriver(AssignDriverRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Request can't be null!");
        }
        Optional<Driver> driver = drivers.findById(request.getDriverId());
        if (driver.isEmpty()) {
            throw new IllegalArgumentException("Driver with id " + request.getDriverId() + " not found!");
        }

        Driver foundDriver = driver.get();
        Vehicle foundVehicle = getVehicleWithoutDriver();
        foundVehicle.setDriver(foundDriver);
        Vehicle savedVehicle = vehicles.save(foundVehicle);

        return mapToAssignDriverResponse(savedVehicle);


    }

    private Vehicle getVehicleWithoutDriver() {
        for (Vehicle vehicle : vehicles.findAll()) {
            if (vehicle.getDriver() == null)
                return vehicle;
        }
        throw new IllegalStateException("No vehicle without driver found!");
    }

    public AssignRouteResponse assignRoute(AssignRouteRequest request){
        Optional <Vehicle> vehicle = vehicles.findById(request.getVehicleId());
        if (vehicle.isEmpty())
            throw new IllegalArgumentException("Vehicle with id " + request.getVehicleId() + " not found!");
        Vehicle foundVehicle = vehicle.get();
        foundVehicle.setDestination(Destination.valueOf(request.getDestination()));


        Route route = new  Route();
        Destination destination = Destination.valueOf(request.getDestination());
        route.setDestination(destination);
        route.setTakeOffPark(request.getTakeOffPark());
        route.setRouteName(request.getTakeOffPark() + " to " + destination);
        route.setDriver(foundVehicle.getDriver());
        Route savedRoute = routes.save(route);


        foundVehicle.setRoute(savedRoute);
        Vehicle savedVehicle = vehicles.save(foundVehicle);

        return mapToAssignRoute(savedVehicle);
    }


}






