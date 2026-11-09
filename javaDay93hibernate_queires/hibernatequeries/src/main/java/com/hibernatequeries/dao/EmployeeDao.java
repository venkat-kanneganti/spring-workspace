package com.hibernatequeries.dao;

import com.hibernatequeries.entity.Employee;

import java.util.List;

public interface EmployeeDao {
    void saveEmployee(Employee emp);
    void updateEmployee(Employee emp);
    void deleteEmployee(Long id);
    Employee getEmployee(Long id);
    List<Employee> getAllEmployees();
    List<Employee> getAllEmployeesBasedonSalary();
    List<Employee> getAllEmployeesBasedonSalary(Double salary);
    Double getMaxSalary();
    List<Employee> getAllEmployeesusingsql();
    List<Employee> getAllEmployeesBasedonSalaryusingsql(Double salary);
    List<Employee> getAllEmployeesBasedonSalaryandNameusingsql(Double salary, String name);
    List<Object[]> getAllNameAndSalaries();

}
