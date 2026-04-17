package com.vehicles;

public abstract class Vehicle {
    private String make;
    private String model;
    private String colour;
    private  double fuelLevel;
    private  int speed;
    public Vehicle(String make, String model, String colour, double fuel_level){
        this.make = make;
        this.model = model;
        this.colour = colour;
        this.fuelLevel = fuel_level;
        this.speed = 0;
    }
    public abstract void accelerate (int speed);
    public abstract void stop();
    public abstract void gas();

    public String getMake(){return make;}
    public  String getModel( ){return model;}
    public String getColour(){ return colour;}
    public double getFuelLevel() { return fuelLevel;}
    public int getSpeed(){return speed;}

    public void setSpeed(int speed) { this.speed = speed; }  // setter
    public void setFuelLevel(double fuel_level) {
        this.fuelLevel = fuel_level; }


    public void showDetails() {
        System.out.println("Make: " + make);
        System.out.println("Model: " + model);
        System.out.println("Colour: " + colour);
        System.out.println("Fuel Level: " + fuelLevel + "L");
        System.out.println("Speed: " + speed + " km/h");
    }
}
