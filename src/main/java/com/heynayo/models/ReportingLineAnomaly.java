package com.heynayo.models;

public class ReportingLineAnomaly extends Anomaly{
    private int delta;

    public ReportingLineAnomaly(Employee employee, int delta) {
        super(employee);
        this.delta = delta;
    }

    @Override
    public void printAnomaly() {
        Employee employee = getEmployee();
        System.out.println(employee.getEmployeeId() + " " + employee.getName() + " " + this.delta);
    }
    public int getDelta() {
        return this.delta;
    }
}
