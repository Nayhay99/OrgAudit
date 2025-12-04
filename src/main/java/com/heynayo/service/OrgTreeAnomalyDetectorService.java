package com.heynayo.service;

import com.heynayo.models.Anomaly;
import com.heynayo.models.Employee;
import com.heynayo.models.ReportingLineAnomaly;
import com.heynayo.models.SalaryAnomaly;
import com.heynayo.repository.OrgTreeRepository;
import com.heynayo.strategies.ReportingLineAnomalyStrategy;
import com.heynayo.strategies.SalaryAnomalyStrategy;

import java.io.IOException;
import java.util.*;

public class OrgTreeAnomalyDetectorService {
    private final OrgTreeRepository repository;
    private final ReportingLineAnomalyStrategy reportingLineAnomalyStrategy;
    private final SalaryAnomalyStrategy salaryAnomalyStrategy;
    private final List<ReportingLineAnomaly> reportingLineAnomalies;
    private final List<SalaryAnomaly> salaryAnomalies;

    public OrgTreeAnomalyDetectorService(OrgTreeRepository repository, ReportingLineAnomalyStrategy reportingLineAnomalyStrategy, SalaryAnomalyStrategy salaryAnomalyStrategy) {
        this.repository = repository;
        this.reportingLineAnomalyStrategy = reportingLineAnomalyStrategy;
        this.salaryAnomalyStrategy = salaryAnomalyStrategy;
        this.reportingLineAnomalies = new ArrayList<ReportingLineAnomaly>();
        this.salaryAnomalies = new ArrayList<SalaryAnomaly>();
    }
    public void analyzeFile(String filePath) throws IOException {
        Employee ceo = repository.createOrgTreeFromSource(filePath);
        BfsOnOrgTree(ceo);
        if(salaryAnomalies.size() == 0) {
            System.out.println("----------------------------------------------------------");
            System.out.println("No anomalies detected in salary structure in the org");
            System.out.println("----------------------------------------------------------");
        } else {
            System.out.println("----------------------------------------------------------");
            System.out.println("Manager Salary Anomalies");
            System.out.println("----------------------------------------------------------");
            System.out.println("Id Name Excess Deficit");
            printAnomaliesDetected(salaryAnomalies);
            System.out.println("----------------------------------------------------------");
            System.out.println("----------------------------------------------------------");

        }
        if(reportingLineAnomalies.size() == 0) {
            System.out.println("----------------------------------------------------------");
            System.out.println("No anomalies detected in reporting structure in the org");
            System.out.println("----------------------------------------------------------");
        } else {
            System.out.println("Reporting Structures Anomalies");
            System.out.println("----------------------------------------------------------");
            System.out.println("EmployeeId EmployeeName ReportingLineExceedsBy");
            printAnomaliesDetected(reportingLineAnomalies);
            System.out.println("----------------------------------------------------------");
            System.out.println("----------------------------------------------------------");

        }
    }


    public void BfsOnOrgTree(Employee ceo) {

        Queue<Employee> queue = new LinkedList<>();
        queue.offer(ceo);
        Map<Employee, Integer> levelMap = new HashMap<>();
        levelMap.put(ceo, 0);

        while (!queue.isEmpty()) {
            Employee currentEmployee = queue.poll();
            int level = levelMap.get(currentEmployee);
            reportingLineAnomalyStrategy.detetctReportingLine(currentEmployee,level,reportingLineAnomalies);
            salaryAnomalyStrategy.detectSalaryAnomaly(currentEmployee,salaryAnomalies);

            for (Employee child : currentEmployee.getSubordinates()) {
                levelMap.put(child, level + 1);
                queue.offer(child);
            }
        }
    }

    public void printAnomaliesDetected(List<? extends Anomaly> anomalies) {
        for(Anomaly anomaly : anomalies) {
            anomaly.printAnomaly();
        }
    }
}
