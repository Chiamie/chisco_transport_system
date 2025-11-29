package org.example.controllers;

import org.example.dtos.requests.AssignDriverRequest;
import org.example.dtos.requests.AssignRouteRequest;
import org.example.dtos.requests.RegisterVehicleRequest;
import org.example.dtos.responses.AssignDriverResponse;
import org.example.dtos.responses.AssignRouteResponse;
import org.example.dtos.responses.RegisterVehicleResponse;
import org.example.services.VehicleServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/vehicle")
public class VehicleController {
    @Autowired
    private VehicleServices vehicleServices;

    @PostMapping("/registerVehicle")
    public RegisterVehicleResponse registerVehicle(@RequestBody RegisterVehicleRequest request){
        return vehicleServices.registerVehicle(request);
    }

    @PatchMapping("/assignDriver")
    public AssignDriverResponse assignDriver(@RequestBody AssignDriverRequest request){
        return vehicleServices.assignDriver(request);
    }

    @PatchMapping("/assignRoute")
    public AssignRouteResponse assignRoute(@RequestBody AssignRouteRequest request){
        return vehicleServices.assignRoute(request);
    }

}
