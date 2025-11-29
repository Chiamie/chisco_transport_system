package org.example.services.fareLogic;

import org.example.data.models.Destination;
import org.springframework.stereotype.Component;

@Component
public class AbujaFareStrategy implements FareStrategy {
    public double calculateFare(Destination destination){
        switch (destination){
            case ENUGU -> {
                return 40000;
            }
            case LAGOS -> {
                return 120000;
            }
            case ANAMBRA -> {
                return 50000;
            }
            case PORT_HARCOURT -> {
                return 60000;
            }
            default -> {
                return 0;
            }

        }
    }
}
