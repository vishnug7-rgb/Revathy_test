package com.designpatterns.structural.facade;

public class FacadeMain {
	public static void main(String[] args) {

        FoodOrderFacade facade = new FoodOrderFacade();

        facade.placeOrder();
    }
}
