package com.hibernate.dao;

import com.hibernate.entity.Employee;

import java.util.List;

public interface EmployeeDao {
    void saveEmployee(Employee emp);
    void updateEmployee(Employee emp);
    void deleteEmployee(Long id);
    Employee getEmployee(Long id);

}
