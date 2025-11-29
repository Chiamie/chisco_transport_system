package org.example.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class Route {
    private String routeName;
    @Id
    private String routeId;
    private Destination destination;
    private String takeOffPark;
    private Driver driver;

}
