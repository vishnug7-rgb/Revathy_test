package com.designpatterns.structural.composite;

import java.util.ArrayList;
import java.util.List;

public class Manager implements Employee {

    private String name;
    private List<Employee> employees = new ArrayList<>();

    public Manager(String name) {
        this.name = name;
    }

    public void addEmployee(Employee emp) {
        employees.add(emp);
    }

    public void removeEmployee(Employee emp) {
        employees.remove(emp);
    }

    @Override
    public void showDetails() {

        System.out.println("Manager: " + name);
//System.out.println(employees.size());
        for(Employee emp : employees) {
            emp.showDetails();
        }
    }
}
