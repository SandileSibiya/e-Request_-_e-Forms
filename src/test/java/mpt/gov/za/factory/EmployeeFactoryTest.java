/*   EmployeeFactoryTest.java (EmployeeFactoryTest class)
     Author: SE Sibiya
     Date: 17 December 2026
 */
package mpt.gov.za.factory;

import mpt.gov.za.domain.Employee;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeFactoryTest {

    @Test
    void createEmployee() {
        Employee employee = EmployeeFactory.createEmployee(
        865617911L,
        "Sandile",
        "Enough",
        "Sibiya",
        "Provincial Treasury",
        "Information Technology"
        );

        assertNotNull(employee);
        System.out.println(employee);
    }
}