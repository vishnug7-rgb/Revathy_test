package com.designpatterns.creational.abstractfactory;

public class LuxuryFactory  implements VehicleFactory {

    public Car createCar() {
        return new LuxuryCar();
    }

    public Bike createBike() {
        return new LuxuryBike();
    }



}
