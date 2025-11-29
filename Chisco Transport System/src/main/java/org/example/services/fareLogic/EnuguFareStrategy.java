package org.example.services.fareLogic;

import org.example.data.models.Destination;
import org.springframework.stereotype.Component;



@Component
public class EnuguFareStrategy implements FareStrategy {

    public String getSupportedPark() {
        return "enugu";
    }

    public double calculateFare(Destination destination){
        switch (destination){
            case ABUJA -> {
                return 45000;
            }
            case LAGOS -> {
                return 75000;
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
