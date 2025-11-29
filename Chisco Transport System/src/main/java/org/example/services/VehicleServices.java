package org.example.services;

import org.example.dtos.requests.AssignDriverRequest;
import org.example.dtos.requests.AssignRouteRequest;
import org.example.dtos.requests.RegisterVehicleRequest;
import org.example.dtos.responses.AssignDriverResponse;
import org.example.dtos.responses.AssignRouteResponse;
import org.example.dtos.responses.RegisterVehicleResponse;

public interface VehicleServices  {
    RegisterVehicleResponse registerVehicle(RegisterVehicleRequest request);
    AssignDriverResponse assignDriver(AssignDriverRequest request);
    AssignRouteResponse assignRoute(AssignRouteRequest request);

}
