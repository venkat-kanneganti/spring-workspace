package com.springboot.springbootwebdata;

import com.springboot.entity.Employee;
import com.springboot.repository.EmployeeRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class SpringbootwebdataApplicationTests {
    @Autowired
    private EmployeeRepository employeeRepository;

    @Test
    void testSaveEmployee() {
        Employee emp = new Employee("harika", "karnataka", 78000D);
        emp = employeeRepository.save(emp);
        System.out.println(emp);
        Assertions.assertNotNull(emp.getId());
    }

    @Test
    void testFindByName() {
        List<Employee> emps = employeeRepository.findByName("bhagath singh");
        emps.forEach(emp->System.out.println(emp));
    }
    @Test
    void testFindByAddress() {
        List<Employee> emps = employeeRepository.findByAddress("Mumbai");
        emps.forEach(emp->System.out.println(emp));
    }
    @Test
    void testFindByNameAndAddress() {
        List<Employee> emps = employeeRepository.findByNameAndAddress("harika", "karnataka");
        emps.forEach(emp->System.out.println(emp));
    }

    @Test
    void testFindByNameOrAddress() {
        List<Employee> emps = employeeRepository.findByNameOrAddress("harika", "usa");
        emps.forEach(emp->System.out.println(emp));
    }

    @Test
    void testFindByNameLike() {
        List<Employee> emps = employeeRepository.findByNameLike("B%");
        emps.forEach(emp->System.out.println(emp));
    }

    @Test
    void testFindBystartingwith() {
        List<Employee> emps = employeeRepository.findByNameStartingWith("A");
        emps.forEach(emp->System.out.println(emp));
    }

    //Executing through query
    @Test
    void testGetAllEmployeesUsingQuery(){
        List<Employee> emps = employeeRepository.getAllEmployees();
        emps.forEach(emp-> System.out.println(emp));
    }

    //Executing through SQLquery
    @Test
    void testGetAllEmployeesUsingSQLQuery(){
        List<Employee> emps = employeeRepository.getAllTheEmployees();
        emps.forEach(emp-> System.out.println(emp));
    }

    @Test
    void  testRangeofSalary(){
        List<Employee> emps = employeeRepository.getAllEmployeesBasedOnSalaries(75000D);
        emps.forEach(emp-> System.out.println(emp));
    }

    @Test
    void  testRangeofSalaryUsingSQLQuery(){
        List<Employee> emps = employeeRepository.getAllEmployeesBasedOnSalariesUsingSQl(75000D);
        emps.forEach(emp-> System.out.println(emp));
    }

}
