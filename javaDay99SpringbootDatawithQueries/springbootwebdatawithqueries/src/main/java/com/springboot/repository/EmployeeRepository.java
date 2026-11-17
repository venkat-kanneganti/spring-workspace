package com.springboot.repository;

import com.springboot.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;


public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    //internallyy it works like this (select * from springbootemployeenew where name ="bhagath singh";)
    //DSL
    List<Employee> findByName(String name); //dsl specification the findByName should be same as Employee.java class
    List<Employee> findByAddress(String address);//dsl specification the findByAddress should be same as Employee.java class
    List<Employee> findByNameAndAddress(String Name, String address);//dsl specification the findByNameAndAddress should be same as Employee.java class
    List<Employee> findByNameOrAddress(String Name, String address);//dsl specification the findByNameOrAddress should be same as Employee.java class
    List<Employee> findByNameLike(String Name);//dsl specification the findByNameLike should be same as Employee.java class
    List<Employee> findByNameStartingWith(String Name);//dsl specification the findByNameStartingWith should be same as Employee.java class

    //using query language
    //TABLE ----> Class Name
    //Column ----> Attribute
    //when we want write queries in jpaqlanguage
    //jpql
    @Query(value = "from Employee")
    List<Employee> getAllEmployees();

    //if we want to write in normal sql query
    //sql
    @Query(value = "select * from springbootemployeenew", nativeQuery = true)
    List<Employee> getAllTheEmployees();

    //if we want to pass the variable from query
    //jpql
    @Query(value = "from Employee where salary <= :salary")
    List<Employee> getAllEmployeesBasedOnSalaries(@Param("salary")Double salary);

    //if we want to write in native sql query with parameter or passing the variable
    //sql
    @Query(value = "select * from springbootemployeenew where salary <= :salary", nativeQuery = true)
    List<Employee> getAllEmployeesBasedOnSalariesUsingSQl(@Param("salary") Double salary);
}
