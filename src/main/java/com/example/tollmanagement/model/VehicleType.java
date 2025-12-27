package com.example.tollmanagement.model;

public enum VehicleType {
    CAR(1.0),
    BUS(2.0),
    TRUCK(3.0);

    private final double ratePerKm;

    VehicleType(double ratePerKm) {
        this.ratePerKm = ratePerKm;
    }

    public double getRatePerKm() {
        return ratePerKm;
    }
}

