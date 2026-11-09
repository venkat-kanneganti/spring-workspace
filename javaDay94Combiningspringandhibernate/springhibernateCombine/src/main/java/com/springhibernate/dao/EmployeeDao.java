package com.springhibernate.dao;

import com.springhibernate.entity.Employee;

import java.util.List;

public interface EmployeeDao {
    void saveEmployee(Employee emp);
    void updateEmployee(Employee emp);
    void deleteEmployee(Long id);
    Employee getEmployee(Long id);
    List<Employee> getAllEmployees();


}
