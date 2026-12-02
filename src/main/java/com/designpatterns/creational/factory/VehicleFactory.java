package com.designpatterns.creational.factory;

public class VehicleFactory {
    static Vehicle getVehicle(String type) {
        if (type.equals("car")) return new Car();
        if (type.equals("bike")) return new Bike();
        return null;
    }


}
