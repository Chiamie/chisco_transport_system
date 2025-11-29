package org.example.services.fareLogic;

import org.example.data.models.Destination;
import org.springframework.stereotype.Component;

@Component
public class PortHarcourtFareStrategy implements FareStrategy {
    public double calculateFare(Destination destination){
        switch (destination){
            case ABUJA -> {
                return 65000;
            }
            case LAGOS -> {
                return 60000;
            }
            default -> {
                return 0;
            }

        }
    }
}
