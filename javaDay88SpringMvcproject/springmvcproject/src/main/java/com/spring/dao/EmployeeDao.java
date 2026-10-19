package com.spring.dao;

import com.spring.model.Employee;

import java.util.List;

public interface EmployeeDao {
    List<Employee> getAllEmployees();
    void saveEmployee(Employee emp);
    void deleteEmployee(Long id);

}
