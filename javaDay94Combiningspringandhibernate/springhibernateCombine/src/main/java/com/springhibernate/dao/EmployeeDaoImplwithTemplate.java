package com.springhibernate.dao;


import com.springhibernate.entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.orm.hibernate5.support.HibernateDaoSupport;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Component(value = "dao2")
public class EmployeeDaoImplwithTemplate  implements EmployeeDao{

    @Autowired
    private HibernateTemplate hibernateTemplate;

    @Override
    @Transactional(rollbackForClassName = {"java.lang.Exception"})
    public void saveEmployee(Employee emp) {
        hibernateTemplate.save(emp);

    }

    @Override
    @Transactional(rollbackForClassName = {"java.lang.Exception"})
    public void updateEmployee(Employee emp) {
        hibernateTemplate.update(emp);
    }

    @Override
    @Transactional(rollbackForClassName = {"java.lang.Exception"})
    public void deleteEmployee(Long id) {
        Employee emp = getEmployee(id);
        hibernateTemplate.delete(emp);

    }

    @Override
    public Employee getEmployee(Long id) {
        return hibernateTemplate.get(Employee.class, id);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return hibernateTemplate.loadAll(Employee.class);
    }
}
