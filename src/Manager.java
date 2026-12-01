// Topics: Inheritance (extends), Polymorphism (method overriding)
public class Manager extends Employee {

    public Manager(int id, String name, String department, double salary)
            throws InvalidEmployeeException {
        super(id, name, department, salary); // call the parent constructor
    }

    @Override
    public String getRole() {
        return "Manager";
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.20; // Manager gets 20% bonus
    }
}
