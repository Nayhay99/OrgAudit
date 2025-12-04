package com.heynayo.strategies.impl;
import com.heynayo.models.Employee;
import com.heynayo.models.SalaryAnomaly;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SalaryAnomalyImplTest {
    private SalaryAnomalyImpl salaryRule;
    private List<SalaryAnomaly> anomalies;

    @BeforeEach
    void setUp() {
        salaryRule = new SalaryAnomalyImpl();
        anomalies = new ArrayList<>();
    }

    @Test
    void testSalaryTooLow() {
        // Avg Sub Salary = 50,000
        // Min Required (1.2x) = 60,000
        // Manager earns 55,000 -> less by nearly 7%
        Employee manager = new Employee(1, "Low", "Earner", 55000);
        manager.setSubordinates(new Employee(2, "Sub", "1", 50000));
        manager.setSubordinates(new Employee(3, "Sub", "2", 50000));

        salaryRule.detectSalaryAnomaly(manager, anomalies);

        assertEquals(1, anomalies.size());
        assertEquals(Math.round((double)(25.0/3)), Math.round(anomalies.get(0).getDeficit()));
        assertEquals("8.33",String.format("%.2f",anomalies.get(0).getDeficit()));
    }

    @Test
    void testSalaryTooHigh() {
        // Avg Sub Salary = 50,000
        // Max Allowed (1.5x) = 75,000
        // Manager earns 80,000 -> excess by nearly 33%
        Employee manager = new Employee(1, "High", "Earner", 80000);
        manager.setSubordinates(new Employee(2, "Sub", "1", 50000));

        salaryRule.detectSalaryAnomaly(manager, anomalies);

        assertEquals(1, anomalies.size());
        assertEquals(Math.round((double)(20.0/3)), Math.round(anomalies.get(0).getExcess()));
    }

    @Test
    void testSalaryJustRight() {
        // Avg Sub Salary = 50,000
        // Range: 60,000 to 75,000
        // Manager earns 70,000 -> Pass
        Employee manager = new Employee(1, "Goldilocks", "Manager", 70000);
        manager.setSubordinates(new Employee(2, "Sub", "1", 50000));

        salaryRule.detectSalaryAnomaly(manager, anomalies);

        assertEquals(0, anomalies.size());
    }

    @Test
    void testNoSubordinatesIgnored() {
        Employee worker = new Employee(4, "Lone", "Worker", 50000);
        salaryRule.detectSalaryAnomaly(worker, anomalies);
        assertEquals(0, anomalies.size());
    }
}
