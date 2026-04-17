package com.vehicles;

public class SportsCar extends Vehicle implements Automobile {

    private int topSpeed;

    public SportsCar(String make, String model, String colour, double fuelLevel, int topSpeed) {
        super(make, model, colour, fuelLevel);
        this.topSpeed = topSpeed;
    }

    @Override
    public void accelerate(int speed) {
        setSpeed(getSpeed() + speed);
        System.out.println("Sports car accelerating");
    }

    @Override
    public void stop() {
        setSpeed(0);
        System.out.println("Sports car stopped");
    }

    @Override
    public void gas() {
        System.out.println("Sports car is being refueled");
    }



    @Override
    public void startEngine() {
        System.out.println("Sports car engine started");
    }

    @Override
    public void stopEngine() {
        System.out.println("Sports car engine stopped.");
    }

    @Override
    public void openTrunk() {
        System.out.println("Sports car trunk opened.");
    }

    @Override
    public void lockDoors() {
        System.out.println("Sports car doors locked.");
    }

    public void move() {
        System.out.println("Sports car is moving.");
    }

    public void showSportsCarDetails() {
        super.showDetails();
        System.out.println("Top Speed: " + topSpeed + " km/h");
    }
}