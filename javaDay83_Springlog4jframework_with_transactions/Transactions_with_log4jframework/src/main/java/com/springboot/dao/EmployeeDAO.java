package com.springboot.dao;

import com.springboot.model.Employee;

import java.util.List;

public interface EmployeeDAO {
    void saveEmployee(Employee emp);
    void updateEmployee(Employee emp);
    void deleteEmployee(Long id);
    Employee getEmployee(Long id);
    List<Employee> getAllEmployees();
    //this is called overloading same method different parameters
    List<Employee> getAllEmployees(String name);
}
