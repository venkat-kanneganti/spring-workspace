package com.spring.dao;

import com.spring.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.util.List;
@Component //if we write @component here without creating bean in xm it will create automatically here using component
public class EmployeeDaoImpl implements EmployeeDao{
    private String Get_ALL = "select * from day63_webapplication_servlet_to_jdbc_employee";
    private String Add_Employee = "insert into day63_webapplication_servlet_to_jdbc_employee(name,address,salary) values(?,?,?)";
    private String Delete_Employee = "delete from day63_webapplication_servlet_to_jdbc_employee where id=?";
    private String Get_One = "select * from day63_webapplication_servlet_to_jdbc_employee where id=?";
    private String Update_Employee = "update day63_webapplication_servlet_to_jdbc_employee set name=?,address=?,salary=? where id=?";
    //if we keep objects as autowired then EmployeeDaoImpl also should have the bean
    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private RowMapper<Employee> rowMapper;

    @Override
    public List<Employee> getAllEmployees() {
        return jdbcTemplate.query(Get_ALL, rowMapper);
    }

    @Override
    public void saveEmployee(Employee emp) {
        jdbcTemplate.update(Add_Employee,emp.getName(),emp.getAddress(),emp.getSalary());

    }

    @Override
    public void deleteEmployee(Long id) {
        jdbcTemplate.update(Delete_Employee,id);

    }

    @Override
    public Employee editEmployee(Long id) {
        return jdbcTemplate.query(Get_One, rowMapper,id).get(0);
                      //(OR)
        //List<Employee> emp =  jdbcTemplate.query(Get_One, rowMapper,id);
        //return emp.get(0);
    }

    @Override
    public void updateEmployee(Employee emp) {
        jdbcTemplate.update(Update_Employee,emp.getName(),emp.getAddress(),emp.getSalary(),emp.getId());

    }


}
