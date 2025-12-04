package com.heynayo;

import com.heynayo.repository.impl.OrgTreeFromCSVRepository;
import com.heynayo.service.OrgTreeAnomalyDetectorService;
import com.heynayo.strategies.ReportingLineAnomalyStrategy;
import com.heynayo.strategies.SalaryAnomalyStrategy;
import com.heynayo.strategies.impl.ReportingLineAnomalyImpl;
import com.heynayo.strategies.impl.SalaryAnomalyImpl;

import java.io.IOException;

public class OrgAudit {
    public static void main(String[] args) {
        String filePath = "";
        if(args.length > 0) {
            filePath = args[0];     
        } else {
            System.out.println("Please provide CSV file path");
            return;
        }
        OrgTreeFromCSVRepository repo = new OrgTreeFromCSVRepository();
        ReportingLineAnomalyStrategy reportingLineAnomalyStrategy = new ReportingLineAnomalyImpl();
        SalaryAnomalyStrategy salaryAnomalyStrategy = new SalaryAnomalyImpl();
        OrgTreeAnomalyDetectorService service = new OrgTreeAnomalyDetectorService(repo, reportingLineAnomalyStrategy, salaryAnomalyStrategy);
        try {
            service.analyzeFile(filePath);
        } catch (IOException e) {
            System.err.println("Error reading the file: " + e.getMessage());
        }
    }
}