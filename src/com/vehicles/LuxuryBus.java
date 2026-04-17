package com.vehicles;

public class LuxuryBus extends Bus {
    private boolean WiFi;

    public LuxuryBus(String make, String model, String colour, double fuelLevel,
                     int passengerCapacity, boolean WiFi) {
        super(make, model, colour, fuelLevel, passengerCapacity);
        this.WiFi = WiFi;
    }

    public void showLuxuryBusDetails() {
        super.showBusDetails();
        System.out.println("WiFi Available: " + (WiFi ? "Yes" : "No"));
    }

}