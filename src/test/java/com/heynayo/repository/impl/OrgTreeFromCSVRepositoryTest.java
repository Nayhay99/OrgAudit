package com.heynayo.repository.impl;
import com.heynayo.models.Employee;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
public class OrgTreeFromCSVRepositoryTest {
    @TempDir
    Path tempDir;

    @Test
    void testLoadValidOrganization() throws IOException {
        // 1. Create a temporary valid CSV file
        Path csvFile = tempDir.resolve("valid_org.csv");
        String content = "Id,firstName,lastName,salary,managerId\n" +
                "1,CEO,Boss,100000,\n" +
                "2,Manager,One,50000,1\n" +
                "3,Worker,Two,30000,2";
        Files.writeString(csvFile, content);

        // 2. Load data
        OrgTreeFromCSVRepository repository = new OrgTreeFromCSVRepository();
        Employee ceo = repository.createOrgTreeFromSource(csvFile.toString());

        // 3. Verify CEO
        assertNotNull(ceo, "CEO should not be null");
        assertEquals(1, ceo.getEmployeeId());
        assertEquals("CEO Boss", ceo.getName());

        // 4. Verify Hierarchy (CEO -> Manager -> Worker)
        List<Employee> ceoSubordinates = ceo.getSubordinates();
        assertEquals(1, ceoSubordinates.size(), "CEO should have 1 direct report");

        Employee manager = ceoSubordinates.get(0);
        assertEquals(2, manager.getEmployeeId());
        assertEquals("Manager One", manager.getName());

        List<Employee> managerSubordinates = manager.getSubordinates();
        assertEquals(1, managerSubordinates.size(), "Manager should have 1 direct report");

        Employee worker = managerSubordinates.get(0);
        assertEquals(3, worker.getEmployeeId());
        assertEquals("Worker Two", worker.getName());
    }

    @Test
    void testLoadUnorderedRows() throws IOException {
        // Scenario: Worker appears BEFORE Manager in the file.
        // The repository must create a "shell" node for the Manager when reading the Worker,
        // and then fill in the Manager's details later.
        Path csvFile = tempDir.resolve("unordered.csv");
        String content = "Id,firstName,lastName,salary,managerId\n" +
                "3,Worker,Early,30000,2\n" + // Refers to manager 2 (manager not created yet)
                "1,CEO,Boss,100000,\n" +
                "2,Manager,Late,50000,1";   // Defines manager 2
        Files.writeString(csvFile, content);

        OrgTreeFromCSVRepository repository = new OrgTreeFromCSVRepository();
        Employee ceo = repository.createOrgTreeFromSource(csvFile.toString());

        assertNotNull(ceo);
        assertEquals(1, ceo.getEmployeeId());

        // Traverse down to find the manager and ensure details were updated correctly
        Employee manager = ceo.getSubordinates().get(0);
        assertEquals(2, manager.getEmployeeId());
        assertEquals("Manager Late", manager.getName(), "Shell node should be updated with real name");
        assertEquals(50000.0, manager.getSalary(), 0.01);

        // Ensure the worker is attached to the manager
        Employee worker = manager.getSubordinates().get(0);
        assertEquals(3, worker.getEmployeeId());
        assertEquals("Worker Early", worker.getName());
    }

    @Test
    void testMalformedDataSkipped() throws IOException {
        Path csvFile = tempDir.resolve("malformed.csv");
        String content = "Id,firstName,lastName,salary,managerId\n" +
                "1,CEO,Boss,100000,\n" +
                "BAD_ID,Manager,One,50000,1\n" + // Invalid ID format
                "2,Manager,Valid,50000,1";     // Valid row
        Files.writeString(csvFile, content);

        OrgTreeFromCSVRepository repository = new OrgTreeFromCSVRepository();
        Employee ceo = repository.createOrgTreeFromSource(csvFile.toString());

        // Should have skipped the bad row and loaded the valid manager
        assertEquals(1, ceo.getSubordinates().size());
        assertEquals(2, ceo.getSubordinates().get(0).getEmployeeId());
    }

    @Test
    void testFileNotFound() {
        OrgTreeFromCSVRepository repository = new OrgTreeFromCSVRepository();

        // Should throw IOException for non-existent file
        assertThrows(IOException.class, () -> {
            repository.createOrgTreeFromSource("non_existent_file.csv");
        });
    }

    @Test
    void testEmptyFile() throws IOException {
        Path csvFile = tempDir.resolve("empty.csv");
        Files.writeString(csvFile, ""); // Empty content

        OrgTreeFromCSVRepository repository = new OrgTreeFromCSVRepository();
        Employee ceo = repository.createOrgTreeFromSource(csvFile.toString());

        assertNull(ceo, "CEO should be null for empty file");
    }
}
