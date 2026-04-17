package com.vehicles;

public class Bus extends Vehicle {
    private int passengerCapacity;

    public Bus(String make, String model, String colour, double fuelLevel, int passengerCapacity) {
        super(make, model, colour, fuelLevel);
        this.passengerCapacity = passengerCapacity;
    }

    @Override
    public void accelerate(int speed) {
        setSpeed(getSpeed() + speed);
        System.out.println("Bus accelerating");
        System.out.println("Current speed: " + getSpeed() + " km/h");
    }

    @Override
    public void stop() {
        setSpeed(0);
        System.out.println("Bus stopped");
    }

    @Override
    public void gas() {
        System.out.println("Bus is being refueled");
    }

    public void showBusDetails() {
        super.showDetails();
        System.out.println("Passenger Capacity: " + passengerCapacity);
    }
}