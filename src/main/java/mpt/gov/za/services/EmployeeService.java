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
    public Employee read(Integer integer) {
        if (employeeRepository.findByEmployeeId(integer) == null) {
            throw new RuntimeException("Employee not found");
        }
        System.out.println("Employee found: ");
        return this.employeeRepository.findByEmployeeId(integer);
    }

    @Override
    public Employee update(Employee employee) {
        if (employeeRepository.findByEmployeeId(employee.getEmployeeId()) != null) {
            throw new RuntimeException("Employee not found");
        }
        return this.employeeRepository.save(employee);
    }

    @Override
    public Employee delete(Integer integer) {
        Employee empl = employeeRepository.findByEmployeeId(integer);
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
