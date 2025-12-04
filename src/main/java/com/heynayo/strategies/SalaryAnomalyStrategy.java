package com.heynayo.strategies;

import com.heynayo.models.Employee;
import com.heynayo.models.SalaryAnomaly;

import java.util.List;

public interface SalaryAnomalyStrategy {
    void detectSalaryAnomaly(Employee employee, List<SalaryAnomaly> anomalies);
}
