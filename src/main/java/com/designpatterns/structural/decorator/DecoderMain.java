package com.designpatterns.structural.decorator;

public class DecoderMain {
	//Simple Coffee, Milk, Sugar
	//Milk,Sugar
	public static void main(String[] args) {

       /* Coffee coffee = new SimpleCoffee();

        coffee = new MilkDecorator(coffee);
        coffee = new SugarDecorator(coffee);

        System.out.println(coffee.getDescription());
        System.out.println(coffee.cost());*/
        
        Coffee coffees =
        	    new SugarDecorator(
        	        new MilkDecorator(
        	            new SimpleCoffee()
        	        )
        	    );
        System.out.println(coffees.getDescription());
        System.out.println(coffees.cost());
        
        Coffee coffees1 =
        	    new SugarDecorator(
        	        new MilkDecorator(
        	        )
        	    );
        System.out.println(coffees1.getDescription());
        System.out.println(coffees1.cost());
    }
}
