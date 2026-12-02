package com.designpatterns.structural.facade;

public class FoodOrderFacade {

    private PaymentService paymentService;
    private RestaurantService restaurantService;
    private DeliveryService deliveryService;

    public FoodOrderFacade() {
        paymentService = new PaymentService();
        restaurantService = new RestaurantService();
        deliveryService = new DeliveryService();
    }

    public void placeOrder() {

        paymentService.makePayment();
        restaurantService.prepareFood();
        deliveryService.assignDelivery();

        System.out.println("Order placed successfully");
    }
}