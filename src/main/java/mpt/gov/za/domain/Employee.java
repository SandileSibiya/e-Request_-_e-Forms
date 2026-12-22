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
    private Long employeeId;
    private String name;
    private String middleName;
    private String lastName;
    private String department;
    private String unit;
    @Lob
    private byte[] signature;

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
        this.signature = builder.build().signature;

    }

    // Getters
    public Long getEmployeeId() {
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

    public byte[] getSignature() {return signature;}

    @Override
    public String toString() {
        return "Employee{" +
                "employeeId=" + employeeId +
                ", name='" + name + '\'' +
                ", middleName='" + middleName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", department='" + department + '\'' +
                ", unit='" + unit + '\'' +
                ", signature='" + signature + '\'' +
                '}';
    }

    // Builder class
    public static class Builder {
            private Long employeeId;
            private String name;
            private String middleName;
            private String lastName;
            private String department;
            private String unit;
            private byte[] signature;

            public Builder setEmployeeId(Long employeeId) {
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

            public Builder setSignature(byte[] signature) {
                this.signature = signature;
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
                this.signature = signature;
                return this;
            }

            public Employee build() {
                return new Employee(this);
            }
    }
}
