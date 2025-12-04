package com.heynayo.models;

public abstract class Anomaly {
    private final Employee employee;
    public Anomaly(Employee employee) {
        this.employee = employee;
    }
    public Employee getEmployee() {
        return this.employee;
    }
    public abstract void printAnomaly();
}
