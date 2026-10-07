package com.springboot.dao;

import com.springboot.model.Employee;

public interface EmployeeDAO {
    void saveEmployee(Employee emp);
    void updateEmployee(Employee emp);
    void deleteEmployee(Long id);
}
