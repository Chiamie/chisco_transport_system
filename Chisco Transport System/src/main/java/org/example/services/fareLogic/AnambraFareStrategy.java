package org.example.services.fareLogic;

import org.example.data.models.Destination;
import org.springframework.stereotype.Component;

@Component
public class AnambraFareStrategy implements FareStrategy {
    public double calculateFare(Destination destination){
        switch (destination){
            case ABUJA -> {
                return 55000;
            }
            case LAGOS -> {
                return 70000;
            }
            case PORT_HARCOURT -> {
                return 20000;
            }
            default -> {
                return 0;
            }

        }
    }
}
