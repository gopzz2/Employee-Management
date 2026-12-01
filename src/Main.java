import java.util.List;
import java.util.Scanner;

// The menu. This is where the program starts (main method).
public class Main {

    private static Scanner sc = new Scanner(System.in);
    private static EmployeeService service = new EmployeeService();

    public static void main(String[] args) {
        System.out.println("=== EMPLOYEE MANAGEMENT SYSTEM ===");
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1: addEmployee(); break;
                case 2: viewAll(); break;
                case 3: searchEmployee(); break;
                case 4: updateSalary(); break;
                case 5: deleteEmployee(); break;
                case 6:
                    System.out.println("Thank you! Goodbye.");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1 to 6.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n1. Add Employee");
        System.out.println("2. View All Employees");
        System.out.println("3. Search Employee by ID");
        System.out.println("4. Update Salary");
        System.out.println("5. Delete Employee");
        System.out.println("6. Exit");
    }

    private static void addEmployee() {
        try {
            int id = readInt("Enter ID: ");
            String name = readString("Enter name: ");
            String dept = readString("Enter department: ");
            double salary = readDouble("Enter salary: ");
            int type = readInt("Type (1 = Manager, 2 = Developer): ");

            Employee emp;
            if (type == 1) {
                emp = new Manager(id, name, dept, salary);
            } else if (type == 2) {
                emp = new Developer(id, name, dept, salary);
            } else {
                System.out.println("Invalid type. Employee not added.");
                return;
            }
            service.addEmployee(emp);
            System.out.println("Employee added successfully!");
        } catch (InvalidEmployeeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewAll() {
        List<Employee> list = service.getAllEmployees();
        if (list.isEmpty()) {
            System.out.println("No employees yet.");
            return;
        }
        System.out.println("\nID    Name            Department   Role       Salary          Bonus");
        System.out.println("---------------------------------------------------------------------");
        for (Employee e : list) {
            System.out.println(e); // calls toString()
        }
        System.out.println("Total employees: " + service.count());
    }

    private static void searchEmployee() {
        try {
            int id = readInt("Enter ID to search: ");
            System.out.println(service.findById(id));
        } catch (InvalidEmployeeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void updateSalary() {
        try {
            int id = readInt("Enter ID: ");
            double salary = readDouble("Enter new salary: ");
            service.updateSalary(id, salary);
            System.out.println("Salary updated!");
        } catch (InvalidEmployeeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deleteEmployee() {
        try {
            int id = readInt("Enter ID to delete: ");
            service.deleteEmployee(id);
            System.out.println("Employee deleted.");
        } catch (InvalidEmployeeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ---------- Safe input helpers (so the app never crashes on wrong input) ----------

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readString(String message) {
        System.out.print(message);
        return sc.nextLine();
    }
}
