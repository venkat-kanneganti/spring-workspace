package com.springboot.springbootjdbc;

import com.springboot.dao.EmployeeDao;
import com.springboot.model.Employee;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class testingSpringbootJdbc {
    @Autowired
    private EmployeeDao employeeDao;

    @Test
    void testSaveEmployee() {
        Employee emp = new Employee("chitraSree", "TamilNadu", 45000D);
        employeeDao.saveEmployee(emp);
        System.out.println("Employee Data saved Successfully");
    }

    @Test
    void testGetEmployee(){
        Employee emp = employeeDao.getEmployee(1L);
        System.out.println(emp);
        Assertions.assertNotNull(emp);
        Assertions.assertTrue(emp.getId()>0);
        Assertions.assertEquals(emp.getId(),1);
    }

    @Test
    void testGetAllEmployee(){
        List<Employee> emp = employeeDao.getAllEmployees();
        Assertions.assertNotNull(emp);
        Assertions.assertEquals(emp.size(),2);
    }
    @Test
    void testUpdateEmployee(){
        Employee emp = employeeDao.getEmployee(1L);
        emp.setName("Surendra");
        employeeDao.updateEmployee(emp);
        emp = employeeDao.getEmployee(1L);
        Assertions.assertNotNull(emp);
        Assertions.assertNotNull(emp.getName(), "Surendra");

    }
    @Test
    void testDeleteEmployee(){
        employeeDao.deleteEmployee(2L);


    }

}
