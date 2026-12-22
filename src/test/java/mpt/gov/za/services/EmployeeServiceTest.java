/*   EmployeeService.java (EmployeeService class)
     Author: SE Sibiya
     Date: 17 December 2026 */
package mpt.gov.za.services;

import mpt.gov.za.domain.Employee;
import mpt.gov.za.factory.EmployeeFactory;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)

class EmployeeServiceTest {
    @Autowired
    private IEmployee employeeService;

    private Employee empl = EmployeeFactory.createEmployee(
            86561791L,
            "Sandile",
            "Enough",
            "Sibiya",
            "Provincial Treasury",
            "Information Technology"
    );

    @Test
    @Order(1)
    void create() {
        Employee createEmployee = employeeService.create(empl);
        assertNotNull(createEmployee);
        System.out.println("Created Employee: " + createEmployee);
    }

    @Test
    @Order(2)
    void read() {
        Employee readEmployee = employeeService.read(empl.getEmployeeId());
        assertNotNull(readEmployee);
        System.out.println("Read Employee: " + readEmployee);
    }

//    @Test
//    @Order(3)
//    void delete() {
//        Employee deleteEmployee = employeeService.delete(empl.getEmployeeId());
//        assertNotNull(deleteEmployee);
//        assertEquals(empl.getEmployeeId(), deleteEmployee.getEmployeeId());
//        System.out.println("Deleted Employee " + deleteEmployee);
//    }

    @Test
    @Order(4)
    void getAllEmployee(){
        for (Employee empl: employeeService.getAllEmployee());
        assertNotNull(empl);
        System.out.println("List of all Employees: " + empl);
    }

}