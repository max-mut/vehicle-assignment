package com.vehicles;

public class Sedan extends Vehicle implements Automobile {

    private int noOfDoors;

    public Sedan(String make, String model, String colour, double fuelLevel, int numberOfDoors) {
        super(make, model, colour, fuelLevel);
        this.noOfDoors = numberOfDoors;
    }

    @Override
    public void accelerate(int speed) {
        setSpeed(getSpeed() + speed);
        System.out.println("Sedan accelerating");
    }

    @Override
    public void stop() {
        setSpeed(0);
        System.out.println("Sedan stopped");
    }

    @Override
    public void gas() {
        System.out.println("Sedan is being fueled");
    }



    @Override
    public void startEngine() {
        System.out.println("Sedan engine started");
    }

    @Override
    public void stopEngine() {
        System.out.println("Sedan engine stopped");
    }

    @Override
    public void openTrunk() {
        System.out.println("Sedan trunk opened");
    }

    @Override
    public void lockDoors() {
        System.out.println("Sedan doors locked");
    }


    public void move() {
        System.out.println("Sedan is moving");
    }

    public void showSedanDetails() {
        super.showDetails();
        System.out.println("Number of doors: " + noOfDoors);
    }
}
