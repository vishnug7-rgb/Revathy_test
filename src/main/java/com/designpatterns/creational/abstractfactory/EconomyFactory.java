package com.designpatterns.creational.abstractfactory;

public class EconomyFactory implements VehicleFactory {

    public Car createCar() {
        return new EconomyCar();
    }

    public Bike createBike() {
        return new EconomyBike();
    }


}
