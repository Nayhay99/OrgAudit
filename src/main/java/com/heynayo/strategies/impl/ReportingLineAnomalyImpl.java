package com.heynayo.strategies.impl;

import com.heynayo.models.Employee;
import com.heynayo.models.ReportingLineAnomaly;
import com.heynayo.strategies.ReportingLineAnomalyStrategy;

import java.util.List;

public class ReportingLineAnomalyImpl implements ReportingLineAnomalyStrategy {
    private static final int MAX_MANAGERS_ALLOWED = 4;
    @Override
    public void detetctReportingLine(Employee employee, int level, List<ReportingLineAnomaly> anomalies) {
        if (level > MAX_MANAGERS_ALLOWED + 1) {
            anomalies.add(new ReportingLineAnomaly(employee,level-(MAX_MANAGERS_ALLOWED+1)));
        }
    }

}
