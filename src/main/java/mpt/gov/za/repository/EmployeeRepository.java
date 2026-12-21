/*
Author: Sibiya SE
Date: 17 December 2026
 */
package mpt.gov.za.repository;

import mpt.gov.za.domain.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    Employee findByEmployeeId(Integer employeeId);
    //Employee findByEmail(String email);
    //Employee findByDepartment(String department);
    Employee findByDepartment(String department);
}
