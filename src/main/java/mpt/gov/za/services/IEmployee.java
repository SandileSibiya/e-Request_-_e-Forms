/*
IEmployee.java (IEmployee Interface)
Author: Sibiya SE
Date: 20 December 2026
 */
package mpt.gov.za.services;

import mpt.gov.za.domain.Employee;

import java.util.List;

public interface IEmployee extends IService <Employee, Integer> {

    List<Employee> getAllEmployee();
}
