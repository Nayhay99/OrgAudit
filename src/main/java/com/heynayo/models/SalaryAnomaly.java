package com.heynayo.models;

public class SalaryAnomaly extends Anomaly{
    private final double excess;
    private final double deficit;


    public SalaryAnomaly(Employee employee, double allowedMaximum, double allowedMinimum) {
        super(employee);
        if(employee.getSalary() > allowedMaximum) {
            this.excess = ((employee.getSalary() - allowedMaximum)/allowedMaximum) * 100;
        } else {
            this.excess = 0;
        }
        if(employee.getSalary() < allowedMinimum) {
            this.deficit = ((allowedMinimum- employee.getSalary())/allowedMinimum) * 100;
        } else {
            this.deficit = 0;
        }
    }

    @Override
    public void printAnomaly() {
        Employee employee = getEmployee();
        System.out.println(employee.getEmployeeId() + " " +
                employee.getName() + " " +
                checkAndPrint(excess)  + " " +
                checkAndPrint(deficit) + " "
        );
    }

    private String checkAndPrint(Double d) {
        if(Double.compare(d,0.0) == 0) {
            return "---";
        } else {
            return String.format("%.2f", d) + "%";
        }
    }
    public double getDeficit() {
        return this.deficit;
    }
    public double getExcess() {
        return this.excess;
    }
}
