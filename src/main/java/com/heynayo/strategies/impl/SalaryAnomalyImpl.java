package com.heynayo.strategies.impl;

import com.heynayo.models.Employee;
import com.heynayo.models.SalaryAnomaly;
import com.heynayo.strategies.SalaryAnomalyStrategy;

import java.util.List;

public class SalaryAnomalyImpl implements SalaryAnomalyStrategy {
    private static final double MIN_SALARY_DELTA = 1.2;
    private static final double MAX_SALARY_DELTA = 1.5;

    @Override
    public void detectSalaryAnomaly(Employee employee, List<SalaryAnomaly> anomalies) {
        List<Employee> subordinates = employee.getSubordinates();

        // No checks for leaf nodes
        if (subordinates.isEmpty()) return;

        double totalSubSalary = 0;
        for (Employee sub : subordinates) {
            totalSubSalary += sub.getSalary();
        }
        double avgSalary = totalSubSalary / subordinates.size();
        double managerSalary = employee.getSalary();
        double allowedMinSalary = MIN_SALARY_DELTA * avgSalary;
        double allowedMaxSalary = MAX_SALARY_DELTA * avgSalary;
        if(managerSalary > allowedMaxSalary || managerSalary < allowedMinSalary) {
            anomalies.add(new SalaryAnomaly(employee,allowedMaxSalary,allowedMinSalary));
        }
    }
}
