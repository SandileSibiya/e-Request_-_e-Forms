/*   EmployeeService.java (EmployeeService class)
     Author: SE Sibiya.
     Date: 20 December 2026 */
package mpt.gov.za.services;

import mpt.gov.za.domain.Employee;
import mpt.gov.za.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService implements IEmployee {
    private final EmployeeRepository employeeRepository;

    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Employee create(Employee employee) {
        if (employeeRepository.findByEmployeeId(employee.getEmployeeId()) != null) {
            throw new RuntimeException("Employee already exists");
        }
        //Save Employee if not exists
        return this.employeeRepository.save(employee);
    }

    @Override
    public Employee read(Long id) {
        if (employeeRepository.findByEmployeeId(id) == null) {
            throw new RuntimeException("Employee not found");
        }
        System.out.println("Employee found: ");
        return this.employeeRepository.findByEmployeeId(id);
    }

    @Override
    public Employee update(Employee employee) {
        if (employeeRepository.findByEmployeeId(employee.getEmployeeId()) == null) {
            throw new RuntimeException("Employee not found");
        }
        return this.employeeRepository.save(employee);
    }

    @Override
    public Employee delete(Long id) {
        Employee empl = employeeRepository.findByEmployeeId(id);
        if (empl == null) {
            throw new RuntimeException("Employee not found.");
        }
        employeeRepository.delete(empl);
        return empl;
    }

    @Override
    public List<Employee> getAllEmployee() {
        return this.employeeRepository.findAll();
    }
}
