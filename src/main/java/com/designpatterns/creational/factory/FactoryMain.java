package com.designpatterns.creational.factory;

public class FactoryMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vehicle car = VehicleFactory.getVehicle("car");
		car.drive();
		
		Vehicle bike = VehicleFactory.getVehicle("bike");
		bike.drive();


	}

}
