package com.hibernate.test;

import com.hibernate.dao.EmployeeDao;
import com.hibernate.dao.EmployeeDaoImpl;
import com.hibernate.entity.Employee;


public class EmployeeTest {
    public static void main(String[] args) {
        EmployeeDao dao = new EmployeeDaoImpl();
        //Employee emp = new Employee("jaswanth", "vijayawada", 46000D);
        //Employee emp = new Employee("sarika", "Ongole", 40000D);
        /*Employee emp = new Employee("Raghavendra", "Tenali", 40000D);
        dao.saveEmployee(emp);
        System.out.println("Employee Data saved to database");
        dao.deleteEmployee(37L);
        System.out.println("Employee Delete Successfully......");*/
        Employee Emp = dao.getEmployee(41L);
        System.out.println(Emp);
        Emp.setName("Murthy41ChangedName");
        dao.updateEmployee(Emp);
        Emp = dao.getEmployee(41L);
        System.out.println(Emp);

    }
}
