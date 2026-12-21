/*
Author: Sibiya SE
Date: 17 December 2026
 */
package mpt.gov.za.domain;

import jakarta.persistence.*;
import jakarta.persistence.Id;

@Entity
public class Employee {
    @Id
    private int employeeId;
    private String name;
    private String middleName;
    private String lastName;
    private String department;
    private String unit;

    //Constructor without parameter
    protected Employee (){
    }

    public Employee(Builder builder) {
        this.employeeId = builder.employeeId;
        this.name = builder.name;
        this.middleName = builder.middleName;
        this.lastName = builder.lastName;
        this.department = builder.department;
        this.unit = builder.unit;

    }

    // Getters
    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getMiddleName() {
        return middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getDepartment() {
        return department;
    }

    public String getUnit() {
        return unit;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "employeeId=" + employeeId +
                ", name='" + name + '\'' +
                ", middleName='" + middleName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", department='" + department + '\'' +
                ", unit='" + unit + '\'' +
                '}';
    }

    // Builder class
    public static class Builder {
            private int employeeId;
            private String name;
            private String middleName;
            private String lastName;
            private String department;
            private String unit;

            public Builder setEmployeeId(int employeeId) {
                this.employeeId = employeeId;
                return this;
            }

            public Builder setName(String name) {
                this.name = name;
                return this;
            }

            public Builder setMiddleName(String middleName) {
                this.middleName = middleName;
                return this;
            }

            public Builder setLastName(String lastName) {
                this.lastName = lastName;
                return this;
            }

            public Builder setDepartment(String department) {
                this.department = department;
                return this;
            }

            public Builder setUnit(String unit) {
                this.unit = unit;
                return this;
            }

            //Copy constructor
            public Builder copy(Employee employee) {
                this.employeeId = employee.employeeId;
                this.name = employee.name;
                this.middleName = employee.middleName;
                this.lastName = employee.lastName;
                this.department = employee.department;
                this.unit = employee.unit;
                return this;
            }

            public Employee build() {
                return new Employee(this);
            }
    }
}
