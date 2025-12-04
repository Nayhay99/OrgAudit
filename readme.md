# OrgAudit Tool


### Project Overview

This tool reads a flat CSV file representing an organizational chart, constructs an `N-ary tree` 
in memory, and performs a `Breadth-First Search (BFS`) to audit the structure against specific constraints.

### Time Complexity: `O(N)`

Where N is the number of employees (rows in the CSV).

1. File Parsing & Tree Construction: `O(N)`
   - The application iterates through the CSV file exactly once line-by-line.
   - Hash map lookups and insertions are `O(1)` on average.
   - Linking a subordinate to a manager is an `O(1)` list insertion.

2. BFS Traversal: `O(N)`
   - Breadth-First Search visits every node (employee) exactly once.
3. Comparisons & Strategy Execution:` O(N)`
   - HierarchyLineReporting / No of managers in bween emp and ceo Rule: `O(1)` per node (simple integer comparison).
   - SalaryAnomarly : For a manager with k subordinates, the rule iterates k times to calculate the average. 
   - Across the entire traversal, the sum of all k (all edges in the tree) is N-1. Thus, the total work for salary calculations across all nodes is linear `O(N)`.

## Space Complexity:`O(N)`

Data Storage: `O(N)` to store Employee objects and the adjacency lists (subordinate references) in memory.

BFS Queue: `O(W)`, where W is the maximum width of the tree (the maximum number of employees at a single hierarchy level). In the worst case (a flat organization), this approaches O(N).

### Key Features
1. Anomaly Detecions
   - Hierarchy Depth Analysis: Identifies employees who have too many managers between them and the CEO.
   - Salary Validation: Analyzes manager salaries against their direct reports to ensuring equitable pay structures (neither underpaid nor overpaid relative to subordinates).
2. Robust CSV Parsing: Handles unordered data (employees appearing before their managers) and malformed rows gracefully.
3. Added tests to double-check the logic
### Assumptions & Constraints

The application logic relies on the following assumptions:

1. Data Assumptions
    - Unique IDs: Every employee has a unique integer ID.
      - Single Root: There is exactly one CEO (an employee with no manager). 
      - Data Format: The CSV is comma-separated with columns: Id,firstName,lastName,salary,managerId.
      - Unordered Rows: The file does not need to be sorted; an employee record can appear before their manager's record.

2. Business Rule Assumptions
   - Depth Limit: An employee is flagged if they have more than 4 managers between them and the CEO.
   - Salary Floor: A manager must earn at least 20% more than the average salary of their direct subordinates.
   - Salary Ceiling: A manager must earn no more than 50% more than the average salary of their direct subordinates.
   - Rounding: Monetary Shortfalls and Excess amounts are rounded to 2 decimal places for reporting.

Design Patterns & Architecture

The application follows SOLID principles and utilizes standard design patterns to ensure maintainability and testability.

1. Repository Pattern

   - Interface: `OrgTreeRepository`

   - Implementation: `OrgTreeRepositoryImpl`

   - Purpose: 
     - Decouples the business logic from the data source. 
     - The Service layer does not know it is reading from a CSV; it could easily be swapped for a db implementation later.

2. Strategy Pattern

    - Interfaces: `ReportingLineAnomalyStrategy`, `SalaryAnomalyStrategy`
    - Implementations: `ReportingLineAnomalyImpl`, `SalaryAnomalyImpl`
    - Purpose: 
      - Encapsulates validation algorithms.
      - New rules can be added without modifying the core traversal logic in the Service layer.

   3. Dependency Injection (DI)
   - Implementation: Constructor Injection in `OrgTreeAnomalyDetectorService`.
   - Purpose: The Service receives its repository and strategies via its constructor


### Prerequisites
- Java: JDK 11 or higher.
- Maven: 3.6+

How to Build and Run

Compile and Test: `mvn clean package`

Run Application: `mvn exec:java`

Replace the csv file path in pom.xml argument


