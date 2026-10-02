import com.springboot.Employee;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class EmployeeTest {
    public static void main(String[] args) {
        ApplicationContext ctx = new ClassPathXmlApplicationContext("spring.xml");
        Employee emp1 = ctx.getBean("e1", Employee.class);
        Employee emp2 = ctx.getBean("e2", Employee.class);
        Employee emp3 = ctx.getBean("e3", Employee.class);
        Employee emp4 = ctx.getBean("e4", Employee.class);
        Employee emp5 = ctx.getBean("e5", Employee.class);
        Employee emp6 = ctx.getBean("e6", Employee.class);
        Employee emp7 = ctx.getBean("e7", Employee.class);
        Employee emp8 = ctx.getBean("e8", Employee.class);
        Employee emp9 = ctx.getBean("e9", Employee.class);
        System.out.println(emp1);
        System.out.println(emp2);
        System.out.println(emp3);
        System.out.println(emp4);
        System.out.println(emp5);
        System.out.println(emp6);
        System.out.println(emp7);
        System.out.println(emp8);
        System.out.println(emp9);
    }

}
