// Topics: Inheritance, Polymorphism
public class Developer extends Employee {

    public Developer(int id, String name, String department, double salary)
            throws InvalidEmployeeException {
        super(id, name, department, salary);
    }

    @Override
    public String getRole() {
        return "Developer";
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.10; // Developer gets 10% bonus
    }
}
