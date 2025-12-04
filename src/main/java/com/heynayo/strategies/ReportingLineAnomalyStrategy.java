package com.heynayo.strategies;

import com.heynayo.models.Employee;
import com.heynayo.models.ReportingLineAnomaly;

import java.util.List;

public interface ReportingLineAnomalyStrategy {
   void detetctReportingLine(Employee employee, int level, List<ReportingLineAnomaly> anomalies);
}
