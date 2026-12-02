package com.designpatterns.creational.prototype;

public class PrototypeMain {
public static void main(String[] args) throws CloneNotSupportedException {
	Student s1 = new Student("A");
	Student s2 = (Student) s1.clone();

}
}
