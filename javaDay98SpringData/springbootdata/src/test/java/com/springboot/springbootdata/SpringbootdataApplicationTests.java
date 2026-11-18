package com.springboot.springbootdata;

import com.springboot.entity.Employee;
import com.springboot.repository.EmployeeRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;

@SpringBootTest
class SpringbootdataApplicationTests {

    @Autowired
    private EmployeeRepository employeeRepository;

    //@Test
    void testSaveEmployee() {
        Employee emp = new Employee("Bhagath", "Delhi", 7600d);
         emp = employeeRepository.save(emp);
        System.out.println(emp);
        Assertions.assertNotNull(emp.getId());
    }

    //@Test
    void testgetEmployee() {
        Optional<Employee> emp = employeeRepository.findById(5L);
        if(emp.isPresent())
            System.out.println(emp.get());
    }

    //@Test
    void testdeleteEmployee() {
        employeeRepository.deleteById(5L);
    }

    //@Test
    void testgetAllEmployees(){
        List<Employee> emps = employeeRepository.findAll();
        /*for(Employee emp: emps)
        {
            System.out.println(emp);
        }*/
        //old traditional approach
        /*for(int i=0;i<=emps.size();i++){
            System.out.println(emps.get(i));
        }*/
        //java 8 feature
        emps.forEach(emp-> System.out.println(emp));
    }
    @Test
    void testUpdateEmployee(){
        Employee emp = null;
        Optional<Employee> optEmp = employeeRepository.findById(1L);
        if(optEmp.isPresent())emp=optEmp.get();
        emp.setName("Surendra Reddy");
        emp.setAddress("Banglore");
        employeeRepository.save(emp);
        System.out.println(emp);
    }



}
