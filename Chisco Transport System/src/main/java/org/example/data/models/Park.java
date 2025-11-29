package org.example.data.models;

import lombok.Data;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
public class Park {
    private String id;
    private String name;
    private HashMap<VehicleType, Integer> numberOfVehicles;
    private Map<Destination, List<Vehicle>> vehiclesByDestination;
}
