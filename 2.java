import java.util.*;

// Custom Exception for Employee Not Found
class EmployeeNotFoundException extends Exception {
    public EmployeeNotFoundException(String message) {
        super(message);
    }
}

public class EmployeeMapDemo {
    private HashMap<Integer, String> employeeMap = new HashMap<>();

    // 1. Add employee
    public void addEmployee(int id, String name) {
        employeeMap.put(id, name);
    }

    // 2 & 3. Get employee name by ID
    public String getEmployeeName(int id) throws EmployeeNotFoundException {
        if (!employeeMap.containsKey(id)) {
            throw new EmployeeNotFoundException("Employee ID not found!");
        }
        return employeeMap.get(id);
    }

    // 4. Display all employees
    public void displayEmployees() {
        System.out.println("Employee Map: " + employeeMap);
    }

    // Main
    public static void main(String[] args) {
        EmployeeMapDemo demo = new EmployeeMapDemo();
        System.out.println("Adding employees...");
        demo.addEmployee(101, "John");
        demo.addEmployee(102, "Jane");
        demo.addEmployee(103, "Mike");
        demo.displayEmployees();

        try {
            System.out.println("Name for ID 102: " + demo.getEmployeeName(102));
            System.out.println("Name for ID 999: " + demo.getEmployeeName(999));
        } catch (EmployeeNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
