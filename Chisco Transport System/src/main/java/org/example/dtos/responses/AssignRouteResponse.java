package org.example.dtos.responses;

import lombok.Data;

@Data
public class AssignRouteResponse {
    private String routeId;
    private String routeName;
    private String driverName;
}
