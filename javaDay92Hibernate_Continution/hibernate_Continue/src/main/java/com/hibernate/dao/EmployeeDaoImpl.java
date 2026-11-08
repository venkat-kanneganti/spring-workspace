package com.hibernate.dao;

import com.hibernate.entity.Employee;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.List;

public class EmployeeDaoImpl implements EmployeeDao{
    private static Session sess;
    @Override
    public void saveEmployee(Employee emp) {
        Transaction tx = sess.beginTransaction();
        sess.persist(emp);
        tx.commit();

    }

    @Override
    public void updateEmployee(Employee emp) {
        Transaction tx = sess.beginTransaction();
        sess.merge(emp);
        tx.commit();

    }

    @Override
    public void deleteEmployee(Long id) {
        Transaction tx = sess.beginTransaction();
        sess.remove(getEmployee(id));
        tx.commit();

    }

    @Override
    public Employee getEmployee(Long id) {
        Employee emp = sess.getReference(Employee.class, id);
        return emp;

    }


    static{
        Configuration cfg = new Configuration();
        cfg.configure("/hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();
        sess = factory.openSession();
    }
}
