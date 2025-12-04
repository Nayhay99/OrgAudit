package com.heynayo.repository.impl;

import com.heynayo.models.Employee;
import com.heynayo.repository.OrgTreeRepository;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

// create Tree from csv
public class OrgTreeFromCSVRepository implements OrgTreeRepository {
    private Employee ceo;
    private final Map<Integer, Employee> employeeMap;


    public OrgTreeFromCSVRepository() {
        employeeMap = new HashMap<>();
        ceo = null;
    }

    @Override
    public Employee createOrgTreeFromSource(String filePath) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isHeader = true;

            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                if (isHeader) {
                    isHeader = false;
                    if (line.toLowerCase().startsWith("id")) continue;
                }

                String[] parts = line.split(",", -1);

                if (parts.length < 4) continue;

                try {
                    int id = Integer.parseInt(parts[0].trim());
                    String first = parts[1].trim();
                    String last = parts[2].trim();
                    double salary = Double.parseDouble(parts[3].trim());

                    Integer managerId = null;
                    if (parts.length >= 5 && !parts[4].trim().isEmpty()) {
                        managerId = Integer.parseInt(parts[4].trim());
                    }

                    if (employeeMap.containsKey(id)) {
                        Employee emp = employeeMap.get(id);
                        emp.setFirstName(first);
                        emp.setLastName(last);
                        emp.setSalary(salary);
                        employeeMap.put(id, emp);
                    } else {
                        Employee emp = new Employee(id, first, last, salary);
                        employeeMap.put(id, emp);
                    }
                    Employee employee = employeeMap.get(id);
                    if (managerId == null) {
                        this.ceo = employee;
                    } else {
                        if (employeeMap.containsKey(managerId)) {
                            Employee manager = employeeMap.get(managerId);
                            manager.setSubordinates(employee);
                            employeeMap.put(managerId, manager);
                        } else {
                            Employee manager = new Employee(managerId, "Unknown", "Manager", 0.0);
                            manager.setSubordinates(employee);
                            employeeMap.put(managerId, manager);
                        }
                    }
                } catch (NumberFormatException e) {
                    System.err.println("Bad row : skipped");
                }
            }
            return this.ceo;
        }
    }

//    public void printTree() {
//        orgTree.printTree(orgTree.getCEO());
//    }


}
