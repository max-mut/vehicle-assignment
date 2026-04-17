package com.vehicles;

public class Main {
    public static void main(String[] args) {

        Motorcycle bike = new Motorcycle("Yamaha", "R1", "Blue", 15, 1000);
        System.out.println("Motorcycle Details:");
        bike.showMotorcycleDetails();
        System.out.println();

        Bus bus = new Bus("Isuzu", "NQR", "Yellow", 60, 50);
        System.out.println("Bus Details:");
        bus.showBusDetails();
        System.out.println();

        LuxuryBus luxuryBus = new LuxuryBus("Mercedes", "Tourismo", "Black", 80, 45, true);
        System.out.println("Luxury Bus Details:");
        luxuryBus.showLuxuryBusDetails();
        System.out.println();

        SchoolBus schoolBus = new SchoolBus("Toyota", "Coaster", "Yellow", 70, 40, "Strathmore");
        System.out.println("School Bus Details:");
        schoolBus.showSchoolBusDetails();
        System.out.println();

        Sedan sedan = new Sedan("Toyota", "Camry", "red", 50, 4);
        System.out.println("Sedan Details:");
        sedan.showSedanDetails();
        sedan.startEngine();
        sedan.move();
        sedan.lockDoors();
        sedan.stopEngine();
        System.out.println();

        SportsCar sportsCar = new SportsCar("Ferrari", "488", "Red", 40, 360);
        System.out.println("Sports Car Details:");
        sportsCar.showSportsCarDetails();
        sportsCar.startEngine();
        sportsCar.move();
        sportsCar.lockDoors();
        sportsCar.stopEngine();
    }
}