
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
    @Autowired
    EmployeeRepository employeeRepository;

    public void deleteEmployeeById(int id) {
        employeeRepository.deleteById(id);
    }
    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }
    public Employee getEmployeeById(int id) {
        return employeeRepository.findById(id).get();
    }
    public Iterable<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
    public Employee updateEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }
}
