package com.epam.campus;

public class Car implements Vehicle {

    @Override
    public void start() {
        System.out.println("Car engine started");
    }

    @Override
    public void move() {
        System.out.println("Car is driving");
    }

    @Override
    public void stop() {
        System.out.println("Car stopped");
    }

    @Override
    public String getFuelType() {
        return "Petrol";
    }
}
