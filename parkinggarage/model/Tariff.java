package com.parkinggarage.model;

import java.time.Duration;
import java.util.HashMap;

public class Tariff {
    private HashMap<String, Double> hourlyRates;

    public Tariff() {
        hourlyRates = new HashMap<>();
        hourlyRates.put("Car", 50.0);
        hourlyRates.put("Bike", 20.0);
    }

    public double calculateFee(String vehicleType, Duration duration) {
        double rate = hourlyRates.getOrDefault(vehicleType, 50.0);
        double hours = Math.ceil(duration.toMinutes() / 60.0);
        return rate * hours;
    }
}