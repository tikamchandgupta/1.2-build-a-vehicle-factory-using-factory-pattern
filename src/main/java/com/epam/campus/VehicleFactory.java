package com.epam.campus;

public class VehicleFactory {
    public Vehicle getInstance(String type){
        switch (type) {
            case "car":
                return new Car();
            case "bike":
                return new Bike();
            case "truck":
                return new Truck();
        }
        throw new IllegalArgumentException("Unknown type");
    }
}
