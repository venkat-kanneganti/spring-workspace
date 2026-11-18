package com.springboot.repository;

import com.springboot.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;


//<Employee, Long> Employee is entity class name, Long is in that table primary key
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
