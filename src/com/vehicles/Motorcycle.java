package com.vehicles;

public class Motorcycle extends Vehicle {
    private int engineCapacity;

    public Motorcycle(String make, String model, String colour, double fuelLevel, int engineCapacity) {
        super(make, model, colour, fuelLevel);
        this.engineCapacity = engineCapacity;
    }

    @Override
    public void accelerate(int speed) {
        setSpeed(getSpeed() + speed);
        System.out.println("Motorcycle accelerating");
        System.out.println("Current speed: " + getSpeed() + " km/h");
    }

    @Override
    public void stop() {
        setSpeed(0);
        System.out.println("Motorcycle stopped.");
    }

    @Override
    public void gas() {
        System.out.println("Motorcycle is being refueled.");
    }

    public void showMotorcycleDetails() {
        super.showDetails();
        System.out.println("Engine Capacity: " + engineCapacity + " cc");
    }
}