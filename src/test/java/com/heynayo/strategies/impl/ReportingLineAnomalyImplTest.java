package com.heynayo.strategies.impl;
import com.heynayo.models.Employee;
import com.heynayo.models.ReportingLineAnomaly;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
public class ReportingLineAnomalyImplTest {
    @Test
    void testDepthThreshold() {
        ReportingLineAnomalyImpl rule = new ReportingLineAnomalyImpl();
        List<ReportingLineAnomaly> anomalies = new ArrayList<>();
        Employee emp = new Employee(1, "Deep", "Employee", 50000);

        // Depth 0 (CEO) -> OK
        rule.detetctReportingLine(emp, 0, anomalies);
        assertTrue(anomalies.isEmpty());

        // Depth 5 (4 managers between) -> OK (Boundary)
        rule.detetctReportingLine(emp, 5, anomalies);
        assertTrue(anomalies.isEmpty());

        // Depth 6 (5 managers between) -> FAIL
        rule.detetctReportingLine(emp, 6, anomalies);
        assertEquals(1, anomalies.size());
        assertEquals(1,anomalies.get(0).getDelta());
    }
}
