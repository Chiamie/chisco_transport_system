package org.example.services.fareLogic;

import org.example.data.models.Destination;

public interface FareStrategy {
    double calculateFare(Destination destination);
}
