package com.springhibernate.dao;


import com.springhibernate.entity.Employee;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import org.springframework.orm.hibernate5.support.HibernateDaoSupport;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public class EmployeeDaoImpl extends HibernateDaoSupport implements EmployeeDao{

    @Override
    @Transactional(rollbackForClassName = {"java.lang.Exception"})
    public void saveEmployee(Employee emp) {
        getHibernateTemplate().save(emp);

    }

    @Override
    @Transactional(rollbackForClassName = {"java.lang.Exception"})
    public void updateEmployee(Employee emp) {
        getHibernateTemplate().update(emp);
    }

    @Override
    @Transactional(rollbackForClassName = {"java.lang.Exception"})
    public void deleteEmployee(Long id) {
        Employee emp = getEmployee(id);
        getHibernateTemplate().delete(emp);

    }

    @Override
    public Employee getEmployee(Long id) {
        return getHibernateTemplate().get(Employee.class, id);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return getHibernateTemplate().loadAll(Employee.class);
    }
}
