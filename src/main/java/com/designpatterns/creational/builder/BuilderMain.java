package com.designpatterns.creational.builder;

import com.designpatterns.creational.builder.Product.Builder;

/*
 * Step-by-step object creation. object has many fields
 * Flow Diagram
Client
  |
  v
Product.builder("P100")
  |
  v
Builder Object Created
  |
  +--> name("Laptop")
  |
  +--> color("Black")
  |
  +--> price(50000)
  |
  v
build()
  |
  v
new Product(builder)
  |
  v
Product Object Returned
 */
//Builder Pattern is used to create complex objects step-by-step.
//Instead of passing many parameters to a constructor, 
//a Builder object is used to set the required properties and finally construct the object using a build() method.
public class BuilderMain {
	public static void main(String[] args) {
        Product product = Product.builder()
        		.productId("12345")
                .name("Product Name")
                .color("Product Color")
                .price(100)
                .build();
        
        

        System.out.println("Product ID is: %s".formatted(product.getProductId()));
        
        //internally
        Builder b = Product.builder();

        b.productId("P101");
        b.name("Laptop");
        b.color("Black");
        b.price(50000);

        Product products = b.build();
        
    }


}
