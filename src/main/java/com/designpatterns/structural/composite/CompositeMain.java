package com.designpatterns.structural.composite;

public class CompositeMain {
	
	public static void main(String[] args) {

        Developer dev1 = new Developer("John");
        Developer dev2 = new Developer("David");

        Manager manager1 = new Manager("Manager-A");
        manager1.addEmployee(dev1);
        manager1.addEmployee(dev2);

        Developer dev3 = new Developer("Peter");

        Manager ceo = new Manager("CEO");
        ceo.addEmployee(manager1);
        ceo.addEmployee(dev3);
        
        ceo.showDetails();
        
    }

}
