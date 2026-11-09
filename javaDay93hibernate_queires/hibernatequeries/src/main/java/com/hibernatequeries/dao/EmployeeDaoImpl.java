package com.hibernatequeries.dao;


import com.hibernatequeries.entity.Employee;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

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
    @Override
    public List<Employee> getAllEmployees(){
        Query<Employee> emps = sess.createQuery("from Employee");
        return emps.getResultList();

    }

    @Override
    public List<Employee> getAllEmployeesBasedonSalary() {
        Query<Employee> emps = sess.createQuery("from Employee e where e.salary <= 12000");
        return emps.getResultList();
    }

    @Override
    public List<Employee> getAllEmployeesBasedonSalary(Double salary) {
        Query<Employee> emps = sess.createQuery("from Employee e where e.salary <= ?1");
        emps.setParameter(1, salary);
        return emps.getResultList();
    }

    @Override
    public Double getMaxSalary() {
        Query<Double> employee = sess.createQuery("select max(salary) from Employee");
        return employee.getSingleResult();
    }

    @Override
    public List<Employee> getAllEmployeesusingsql() {
        Query<Employee> emps = sess.createNativeQuery("select * from day63_webapplication_servlet_to_jdbc_employee;").addEntity(Employee.class);
        return emps.getResultList();
    }

    @Override
    public List<Employee> getAllEmployeesBasedonSalaryusingsql(Double salary) {
        Query<Employee> emps = sess.createNativeQuery("select * from from day63_webapplication_servlet_to_jdbc_employee where salary <= ?1").addEntity(Employee.class);
        emps.setParameter(1, salary);
        return emps.getResultList();
    }

    @Override
    public List<Employee> getAllEmployeesBasedonSalaryandNameusingsql(Double salary, String name) {
        Query<Employee> emps = sess.createNativeQuery("select *  from day63_webapplication_servlet_to_jdbc_employee where salary <= ?1 and name = ?2").addEntity(Employee.class);
        emps.setParameter(1, salary);
        emps.setParameter(2, name);
        return emps.getResultList();
    }

    @Override
    public List<Object[]> getAllNameAndSalaries() {
        Query<Object[]> emps = sess.createQuery("select name, salary from Employee");
        return emps.getResultList();
    }


    static{
        Configuration cfg = new Configuration();
        cfg.configure("/hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();
        sess = factory.openSession();
    }
}
