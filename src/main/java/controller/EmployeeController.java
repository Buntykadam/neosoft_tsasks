package controller;

import dto.EmployeeDTO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import service.EmployeeService;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    public EmployeeDTO createEmployee(@Valid @RequestBody EmployeeDTO employeeDTO) {
        return service.createEmployee(employeeDTO);
    }

    @GetMapping
    public List<EmployeeDTO> getAllEmployees() {
        return service.getAllEmployees();
    }

    @GetMapping("/{id}")
    public EmployeeDTO getEmployeeById(@PathVariable Long id) {
        return service.getEmployeeById(id);
    }

    @PutMapping("/{id}")
    public EmployeeDTO updateEmployee(@PathVariable Long id, @Valid @RequestBody EmployeeDTO employeeDTO) {
        return service.updateEmployee(id, employeeDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteEmployeeById(@PathVariable Long id) {
        service.deleteEmployeeById(id);
    }

    @GetMapping("/email/{email}")
    public EmployeeDTO getEmployeeByEmail(@PathVariable String email) {
        return service.getEmployeeByEmail(email);
    }

    @GetMapping("/salary/{salary}")
    public EmployeeDTO getEmployeeBySalary(@PathVariable Double salary) {
        return service.getEmployeeBySalary(salary);
    }
}
