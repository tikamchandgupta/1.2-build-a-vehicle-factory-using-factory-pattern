package com.epam.campus;

public class Truck implements Vehicle {

    @Override
    public void start() {
        System.out.println("Truck engine started with heavy rumble");
    }

    @Override
    public void move() {
        System.out.println("Truck is hauling cargo");
    }

    @Override
    public void stop() {
        System.out.println("Truck stopped after braking");
    }

    @Override
    public String getFuelType() {
        return "Diesel";
    }
}
