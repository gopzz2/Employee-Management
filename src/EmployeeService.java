import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// This class does the CRUD work: Create, Read, Update, Delete.
// Topics: Collections (HashMap, ArrayList), Exception Handling
public class EmployeeService {

    // HashMap = key-value storage. Key = employee ID, Value = Employee object.
    // Finding an employee by ID is very fast.
    private Map<Integer, Employee> employees = new HashMap<>();

    // CREATE
    public void addEmployee(Employee emp) throws InvalidEmployeeException {
        if (employees.containsKey(emp.getId())) {
            throw new InvalidEmployeeException("Employee ID " + emp.getId() + " already exists.");
        }
        employees.put(emp.getId(), emp);
    }

    // READ (all) - returns a List so we can loop over it
    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees.values());
    }

    // READ (one)
    public Employee findById(int id) throws InvalidEmployeeException {
        Employee emp = employees.get(id);
        if (emp == null) {
            throw new InvalidEmployeeException("No employee found with ID " + id + ".");
        }
        return emp;
    }

    // UPDATE
    public void updateSalary(int id, double newSalary) throws InvalidEmployeeException {
        Employee emp = findById(id);
        emp.setSalary(newSalary);
    }

    // DELETE
    public void deleteEmployee(int id) throws InvalidEmployeeException {
        findById(id); // throws an exception if it does not exist
        employees.remove(id);
    }

    public int count() {
        return employees.size();
    }
}
