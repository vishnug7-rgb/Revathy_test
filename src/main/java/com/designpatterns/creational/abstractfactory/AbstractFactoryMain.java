package com.designpatterns.creational.abstractfactory;

public class AbstractFactoryMain {
	public static void main(String[] args) {

        VehicleFactory luxuryVehicleFactory = new LuxuryFactory();

        Car luxuryCar = luxuryVehicleFactory.createCar();
        Bike luxuryBike = luxuryVehicleFactory.createBike();

        luxuryCar.drive();
        luxuryBike.ride();
        
        VehicleFactory economyVehicleFactory = new EconomyFactory();

        Car economyCar = economyVehicleFactory.createCar();
        Bike economyBike = economyVehicleFactory.createBike();

        economyCar .drive();
        economyBike.ride();
    }

}
