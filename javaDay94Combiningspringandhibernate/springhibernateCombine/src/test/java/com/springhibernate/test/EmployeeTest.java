package com.springhibernate.test;


import com.springhibernate.dao.EmployeeDao;
import com.springhibernate.dao.EmployeeDaoImpl;
import com.springhibernate.entity.Employee;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.orm.hibernate5.HibernateTemplate;

import java.awt.desktop.AppEvent;

public class EmployeeTest {
    public static void main(String[] args) {
        ApplicationContext ctx = new ClassPathXmlApplicationContext("spring.xml");
        EmployeeDao dao = ctx.getBean("dao2", EmployeeDao.class);
        for(Employee emp: dao.getAllEmployees())
            System.out.println(emp);
        /*Employee employee = dao.getEmployee(40L);
        System.out.println(employee);
        employee.setName("Harika");
        dao.updateEmployee(employee);
        dao.getEmployee(43L);
        System.out.println(employee);
        Employee emp = new Employee("bcbcbc", "acacaca",2345678D);
        dao.saveEmployee(emp);
        System.out.println("Employee is saved");
        dao.deleteEmployee(45L);
        System.out.println("Deleted Employee Successfully");*/







    }
}
