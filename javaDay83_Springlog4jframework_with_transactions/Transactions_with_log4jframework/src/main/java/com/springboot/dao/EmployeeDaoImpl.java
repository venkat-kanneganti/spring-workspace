package com.springboot.dao;

import com.springboot.model.Employee;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public class EmployeeDaoImpl implements EmployeeDAO{
    //step-2:
    private String Insert = "insert into day63_webapplication_servlet_to_jdbc_employee(name,address,salary) values(?,?,?)";
    private String Update = "update day63_webapplication_servlet_to_jdbc_employee set name=?,address=?,salary=? where id=?";
    private String Delete = "delete from day63_webapplication_servlet_to_jdbc_employee where id=?";
    private String Get_OneRecord ="select * from day63_webapplication_servlet_to_jdbc_employee where id=?";
    private String getAllEmployees = "select * from day63_webapplication_servlet_to_jdbc_employee";
    private String searchAll = "select * from day63_webapplication_servlet_to_jdbc_employee where name like upper(?) ";
    //step-6:
    private JdbcTemplate jdbcTemplate;

    //step-7 by right click on step-6 generate setter method after create bean to call this setter method
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    @Override
    //springTransaction Step-2
    //we have to tell in the @Transaction(Which exception will arrive so we all exception super class here)
    //@Transactional(rollbackForClassName = {"java.lang.Exception"})
    @Transactional
    public void saveEmployee(Employee emp) {
        //Step-1: to save emp in database i have to know connection of db
        //we have to tell the query that we are going to execute
        //step-3: we need jdbc template and we need datasource which is created in spring.xml
        //step-9 we can call jdbc template bean
        jdbcTemplate.update(Insert, emp.getName(),emp.getAddress(),emp.getSalary());
        //now we have to test this class by creating test in src/test
        //throw new RuntimeException("testing exception");
    }

    @Override
    public void updateEmployee(Employee emp) {
        jdbcTemplate.update(Update, emp.getName(),emp.getAddress(),emp.getSalary(),emp.getId());
    }

    @Override
    public void deleteEmployee(Long id) {
        jdbcTemplate.update(Delete,id);

    }

    @Override
    public Employee getEmployee(Long id) {
        //here employee convert to rowmapper and get employee record
        //jdbcTemplate.query used to execute select query
        List<Employee> emps = jdbcTemplate.query(Get_OneRecord, new EmployeeRowMapper(),id);
        return emps.get(0);
    }

    @Override
    public List<Employee> getAllEmployees() {
        List<Employee> emps = jdbcTemplate.query(getAllEmployees, new EmployeeRowMapper());
        return emps;
    }

    @Override
    public List<Employee> getAllEmployees(String name) {
        List<Employee> emps = jdbcTemplate.query(searchAll, new EmployeeRowMapper(),name);
        return emps;
    }
}
