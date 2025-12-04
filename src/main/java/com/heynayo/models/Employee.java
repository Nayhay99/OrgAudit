package com.heynayo.models;

import java.util.ArrayList;
import java.util.List;

public class Employee {
    private int employeeId;
    private String firstName;
    private String lastName;
    private double salary;
    private List<Employee> subordinates;

    public Employee(int id, String firstName, String lastName, double salary) {
        this.employeeId = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.salary = salary;
        this.subordinates = new ArrayList<>();
    }

    public int getEmployeeId() {
        return employeeId;
    }
    public double getSalary () {
        return salary;
    }

    public List<Employee> getSubordinates() {
        return subordinates;
    }

    public String getName() {
        return firstName + " " + lastName;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setFirstName(String name) {
        this.firstName = name;
    }

    public void setLastName(String name) {
        this.lastName = name;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setSubordinates(Employee employee) {
        this.subordinates.add(employee);
    }

}
