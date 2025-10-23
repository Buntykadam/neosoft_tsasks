package service;

import dto.EmployeeDTO;
import entity.Employee;

import java.util.List;

public interface EmployeeService {

    List<EmployeeDTO> getAllEmployees();
    EmployeeDTO getEmployeeById(Long id);
    EmployeeDTO createEmployee(EmployeeDTO employeeDTO);
    EmployeeDTO updateEmployee(Long id, EmployeeDTO employeeDTO);
    void deleteEmployeeById(Long id);
    EmployeeDTO getEmployeeByEmail(String email);
    EmployeeDTO getEmployeeBySalary(Double salary);
}
