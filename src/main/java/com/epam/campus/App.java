package com.epam.campus;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        VehicleFactory vehicleFactory = new VehicleFactory();
        Vehicle car = vehicleFactory.getInstance("car");
        Vehicle truck = vehicleFactory.getInstance("truck");
        car.drive();
        truck.drive();
    }
}
