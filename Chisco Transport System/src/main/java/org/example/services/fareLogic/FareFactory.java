package org.example.services.fareLogic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class FareFactory {
    private final Map<String, FareStrategy> fareStrategies;



    @Autowired
    public FareFactory(List<FareStrategy> strategyList) {
        fareStrategies = new HashMap<>();

        for (FareStrategy strategy : strategyList) {
            if (strategy instanceof LagosFareStrategy) {
                fareStrategies.put("lagos", strategy);
            } else if (strategy instanceof AbujaFareStrategy) {
                fareStrategies.put("abuja", strategy);
            } else if (strategy instanceof EnuguFareStrategy) {
                fareStrategies.put(((EnuguFareStrategy) strategy).getSupportedPark(), strategy);
            } else if (strategy instanceof AnambraFareStrategy) {
                fareStrategies.put("anambra", strategy);
            } else if (strategy instanceof PortHarcourtFareStrategy) {
                fareStrategies.put("portharcourt", strategy);
            }
        }
    }


    public FareStrategy getFareStrategy(String parkName) {
        FareStrategy strategy = fareStrategies.get(parkName.toLowerCase());
        if (strategy == null) throw new IllegalArgumentException("No fare strategy for park: " + parkName);
        return strategy;
    }

}
