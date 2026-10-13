package com.spring.dao;

import com.spring.model.Employee;
import lombok.Setter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import java.util.List;

public class EmployeeDaoImpl implements EmployeeDao{
    private String Get_ALL = "select * from day63_webapplication_servlet_to_jdbc_employee";

    @Setter
    private JdbcTemplate jdbcTemplate;
    private RowMapper<Employee> rowMapper;

    public void setRowMapper(RowMapper<Employee> rowMapper) {
        this.rowMapper = rowMapper;
    }


    @Override
    public List<Employee> getAllEmployees() {
        return jdbcTemplate.query(Get_ALL, rowMapper);
    }


}
