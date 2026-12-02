package com.designpatterns.structural.decorator;
//Decorator Pattern is a structural design pattern used to add new behavior to an object dynamically without modifying its existing code.
//InputStream in =
//new BufferedInputStream(
//    new FileInputStream("data.txt"));
public interface Coffee {
	public String getDescription();
	public double cost();
}
