package mpt.gov.za.factory;

import mpt.gov.za.domain.Employee;
import mpt.gov.za.util.Helper;

public class EmployeeFactory {
    public static Employee createEmployee(Integer employeeId, String name, String middleName, String lastName, String department, String unit) {

        // Check if any fields are empty
        if (employeeId == null || name.isEmpty() || lastName.isEmpty() || department.isEmpty() || unit.isEmpty()) {
            throw new IllegalArgumentException("All Employee details are required");
        }

        if (Helper.isValidDepartment(department)){
            throw new IllegalArgumentException("This is department name is unknown");
        }
        return new Employee.Builder()
                .setEmployeeId(employeeId)
                .setName(name)
                .setMiddleName(middleName)
                .setLastName(lastName)
                .setDepartment(department)
                .setUnit(unit)
                .build();
    }
}
