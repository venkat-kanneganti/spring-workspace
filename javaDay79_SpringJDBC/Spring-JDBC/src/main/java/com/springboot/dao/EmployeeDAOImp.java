package com.springboot.dao;

import com.springboot.model.Employee;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;

public class EmployeeDAOImp implements  EmployeeDAO{
    private String Insert = "insert into day63_webapplication_servlet_to_jdbc_employee(name,address,salary) values(?,?,?)";
    //to execute string Insert // here we create a jdbc template //step-5
    private JdbcTemplate jdbcTemplate;

    //overriding the save employeee
    //Employee emp we have to keep in the database so we need source in spring we created a bean DriverManagerDataSource in spring.xml
    @Override
    public void saveEmployee(Employee emp) {
        //step-6
        jdbcTemplate.update(Insert, emp.getName(),emp.getAddress(),emp.getSalary());
    }//step-4
    public void setDataSource(DataSource dataSource) {
        //step-5.1 Data source is nothing but a database connection
        jdbcTemplate = new JdbcTemplate(dataSource);
    }
}
