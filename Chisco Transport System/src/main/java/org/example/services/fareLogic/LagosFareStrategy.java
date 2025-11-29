package org.example.services.fareLogic;

import org.example.data.models.Destination;
import org.springframework.stereotype.Component;

@Component
public class LagosFareStrategy implements FareStrategy {
    public double calculateFare(Destination destination){
        switch (destination){
            case ENUGU -> {
                return 70000;
            }
            case ABUJA -> {
                return 120000;
            }
            case ANAMBRA -> {
                return 60000;
            }
            case PORT_HARCOURT -> {
                return 55000;
            }
            default -> {
                return 0;
            }

        }
    }
}
