package org.example.services.fareLogic;

import org.example.data.models.Destination;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


public class FareCalculator {
    private FareStrategy fareStrategy;

    public FareCalculator(FareStrategy fareStrategy) {
        this.fareStrategy = fareStrategy;
    }

    public double calculateFare(Destination destination) {
        return fareStrategy.calculateFare(destination);
    }
}
