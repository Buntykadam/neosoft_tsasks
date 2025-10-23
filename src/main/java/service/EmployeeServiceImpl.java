package service;

import dto.EmployeeDTO;
import entity.Employee;
import exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import repository.EmployeeRepository;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeServiceImpl(EmployeeRepository repo) {
        this.repo = repo;
    }

   private EmployeeDTO convertToDTO(Employee employee) {
        return new EmployeeDTO(employee.getId(),employee.getFirstName(), employee.getLastName(), employee.getEmail());
    }

    private Employee convertToEntity(EmployeeDTO employeeDTO) {
        Employee employee = new Employee();
        employee.setId(employeeDTO.getId());
        employee.setFirstName(employeeDTO.getFirstName());
        employee.setLastName(employeeDTO.getLastName());
        employee.setEmail(employeeDTO.getEmail());
        return employee;
    }

    @Override
    public List<EmployeeDTO> getAllEmployees() {
        List<Employee> employees = repo.findAll();
        return employees.stream().map(this::convertToDTO).toList();
    }

    @Override
    public EmployeeDTO getEmployeeById(Long id) {
        Employee employee = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
        return convertToDTO(employee);
    }

    @Override
    public EmployeeDTO createEmployee(EmployeeDTO employeeDTO) {
        Employee employee = convertToEntity(employeeDTO);
        Employee savedEmployee = repo.save(employee);
        return convertToDTO(savedEmployee);
    }

    @Override
    public EmployeeDTO updateEmployee(Long id, EmployeeDTO employeeDTO) {
        Employee existingEmployee = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
        existingEmployee.setFirstName(employeeDTO.getFirstName());
        existingEmployee.setLastName(employeeDTO.getLastName());
        existingEmployee.setEmail(employeeDTO.getEmail());
        Employee updatedEmployee = repo.save(existingEmployee);
        return convertToDTO(updatedEmployee);
    }

    @Override
    public void deleteEmployeeById(Long id) {
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("Employee not found with id: " + id);
        } else {
            repo.deleteById(id);
        }
    }

    @Override
    public EmployeeDTO getEmployeeByEmail(String email) {
        Employee employee = repo.findByEmail(email);
        if (employee == null) {
            throw new ResourceNotFoundException("Employee not found with email: " + email);
        }
        return convertToDTO(employee);
    }

    @Override
    public EmployeeDTO getEmployeeBySalary(Double salary) {
        List<Employee> employees = repo.findBySalary(salary);
        if (employees.isEmpty()) {
            throw new ResourceNotFoundException("Employee not found with salary: " + salary);
        }
        return convertToDTO(employees.get(0));
    }

}
