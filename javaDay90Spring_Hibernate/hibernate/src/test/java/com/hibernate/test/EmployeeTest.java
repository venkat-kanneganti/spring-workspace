package com.hibernate.test;

import com.hibernate.entity.Employee;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class EmployeeTest {
    public static void main(String[] args) {
        //remember these steps//read xml to reead  we use Configuration
        //step-1
        Configuration cfg = new Configuration();
        cfg.configure("/hibernate.cfg.xml");
        //step-2
        SessionFactory factory = cfg.buildSessionFactory();
        //step-3
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        Employee emp = new Employee(41L, "Murthy", "Hyderabad", 78000D);
        session.persist(emp);
        tx.commit(); 
        session.close();

    }
}
