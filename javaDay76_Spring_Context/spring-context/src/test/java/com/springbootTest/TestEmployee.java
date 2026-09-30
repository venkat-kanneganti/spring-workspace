package com.springbootTest;

import com.springboot.Employee;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestEmployee {
    public static void main(String[] args) {
        //creating object  to call beans from spring.xml
        ApplicationContext ctx =  new ClassPathXmlApplicationContext("spring.xml");
        //calling bean data with Employee object reference from e1
        //Employee emp = (Employee) ctx.getBean("e1");
        //Employee emp1 = (Employee) ctx.getBean("e6");
        // (OR)without typecasting, giving Employee.class as 2nd argument
        Employee em = ctx.getBean("e5", Employee.class);
        em.setId(12L);
        em.setName("venkat");
        em.setSalary(90000D);

        // it prints in hash code
        //System.out.println(emp);
        //provides error there is  no bean name with e6
        //System.out.println(emp1);
        // it prints in hash code
        System.out.println(em);
        // to get actual data of bean what is inside of bean we have to implement tostring()

    }
}
