package com.springbootTest;

import com.springboot.Employee;
import com.springboot.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;

public class TestEmployee {
    public static void main(String[] args) {
        //creating object  to call beans from spring.xml
        //we can  call spring.xml from outside any folder with FileSystemXmlApplicationContext
        //ApplicationContext ctx =  new FileSystemXmlApplicationContext("D:/Learning related stuff/spring.xml");
        ApplicationContext ctx =  new ClassPathXmlApplicationContext("spring.xml");
        //ctx is container to get all beans stored in the ctx
        //calling bean data with Employee object reference from e1 through setter method
        //we have to pass setter methods in employee other wise bean will get error while calling beans
        Employee emp1 = ctx.getBean("e1", Employee.class);
        // it prints in hash code
        // to get actual data of bean what is inside of bean we have to implement tostring() in employee class
        System.out.println(emp1);
        Employee emp2 = ctx.getBean("e2", Employee.class);
        System.out.println(emp2);
        //calling bean data with Employee object reference from e3 through constructor
        //we have to pass constructor with parameters in employee other wise bean will get error while calling beans
        Employee emp3 = ctx.getBean("e3", Employee.class);
        System.out.println(emp3);
        //we can mix property and constructor args in one bean and call that bean
        Employee emp4 = ctx.getBean("e4", Employee.class);
        System.out.println(emp4);

        Student s1 = ctx.getBean("s1", Student.class);
        System.out.println(s1);


    }
}
