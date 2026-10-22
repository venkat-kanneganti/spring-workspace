package com.spring.dao;

import com.spring.model.Employee;

import java.util.List;

public interface EmployeeDao {
    //it returns the list of employees
    List<Employee> getAllEmployees();
    //it returns nothing is is just saving
    void saveEmployee(Employee emp);
    //it returns nothing is is just deleting
    void deleteEmployee(Long id);
    Employee editEmployee(Long id);
    void updateEmployee(Employee emp);

}
