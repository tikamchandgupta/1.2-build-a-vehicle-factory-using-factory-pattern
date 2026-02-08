package com.epam.campus;

public class Bike implements Vehicle {

    @Override
    public void start() {
        System.out.println("Bike ride started");
    }

    @Override
    public void move() {
        System.out.println("Bike is moving by pedaling");
    }

    @Override
    public void stop() {
        System.out.println("Bike stopped");
    }

    @Override
    public String getFuelType() {
        return "Human Power";
    }
}
