package com.designpatterns.creational.builder;

public class Product {
    private final String productId;
    private final String name;
    private final String color;
    private final int price;

    private Product(Builder builder) {
        this.productId = builder.productId;
        this.name = builder.name;
        this.color = builder.color;
        this.price = builder.price;
    }

    public String getProductId() {
		return productId;
	}

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String productId;
        private String name;
        private String color;
        private int price;

       
       
        public Builder productId(String productId) {
            this.productId = productId;
            return this;
        }
        
		public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder color(String color) {
            this.color = color;
            return this;
        }

        public Builder price(int price) {
            this.price = price;
            return this;
        }

        public Product build() {
            return new Product(this);
        }
    }
}
