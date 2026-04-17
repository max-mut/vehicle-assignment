package com.vehicles;

public class SchoolBus extends Bus {
    private String schoolName;

    public SchoolBus(String make, String model, String colour, double fuelLevel,
                     int passengerCapacity, String schoolName) {
        super(make, model, colour, fuelLevel, passengerCapacity);
        this.schoolName = schoolName;
    }

    public void showSchoolBusDetails() {
        super.showBusDetails();   // calls Bus which calls Vehicle
        System.out.println("School Name: " + schoolName);
    }
}