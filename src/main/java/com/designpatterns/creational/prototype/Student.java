package com.designpatterns.creational.prototype;

public class Student implements Cloneable {
	    String name;

	    Student(String name) {
	        this.name = name;
	    }

	    public Object clone() throws CloneNotSupportedException {
	        return super.clone();
	    }
	}

