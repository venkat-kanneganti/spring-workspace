package com.springboot.dao;

import com.springboot.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
public class EmployeeDaoImpl implements EmployeeDao{

    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private RowMapper<Employee> rowMapper;
    public String Insert = "insert into springbootemployee(name, address, salary) values(?,?,?)";
    public String Update = "update springbootemployee set name=?,address=?,salary=? where id =?";
    public String Delete = "delete from springbootemployee where id =?";
    public String Get_All = "select * from springbootemployee";
    public String Get_One = "select * from springbootemployee where id =?";

    @Override
    @Transactional(rollbackForClassName = {"java.lang.Exception"})
    public void saveEmployee(Employee employee) {
        jdbcTemplate.update(Insert, employee.getName(),employee.getAddress(),employee.getSalary());
        //throw new RuntimeException();
    }

    @Override
    @Transactional(rollbackForClassName = {"java.lang.Exception"})
    public void updateEmployee(Employee employee) {
        jdbcTemplate.update(Update, employee.getName(),employee.getAddress(),employee.getSalary(),employee.getId());
    }

    @Override
    @Transactional(rollbackForClassName = {"java.lang.Exception"})
    public void deleteEmployee(Long id) {
        jdbcTemplate.update(Delete,id);

    }

    @Override
    public Employee getEmployee(Long id) {
        List<Employee> emp = jdbcTemplate.query(Get_One,rowMapper,id);
        return emp.get(0);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return jdbcTemplate.query(Get_All,rowMapper);
    }
}
