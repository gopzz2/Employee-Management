// Topics: Class, Object, Encapsulation, Abstraction
// "abstract" means: you cannot create a plain Employee.
// You must create a Manager or a Developer (a specific type).
public abstract class Employee {

    // private = hidden from outside (Encapsulation)
    private int id;
    private String name;
    private String department;
    private double salary;

    // Constructor: runs when a new object is created
    public Employee(int id, String name, String department, double salary)
            throws InvalidEmployeeException {
        if (id <= 0) {
            throw new InvalidEmployeeException("ID must be greater than 0.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidEmployeeException("Name cannot be empty.");
        }
        if (salary < 0) {
            throw new InvalidEmployeeException("Salary cannot be negative.");
        }
        this.id = id;
        this.name = name.trim();
        this.department = department.trim();
        this.salary = salary;
    }

    // Getters: the safe way to READ private data
    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }

    // Setter: the safe way to CHANGE private data (with a check)
    public void setSalary(double salary) throws InvalidEmployeeException {
        if (salary < 0) {
            throw new InvalidEmployeeException("Salary cannot be negative.");
        }
        this.salary = salary;
    }

    // Abstract methods: every child class MUST write its own version
    public abstract String getRole();
    public abstract double calculateBonus();

    @Override
    public String toString() {
        return String.format("%-5d %-15s %-12s %-10s Rs.%-10.2f Bonus: Rs.%.2f",
                id, name, department, getRole(), salary, calculateBonus());
    }
}
