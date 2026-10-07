import com.springboot.dao.EmployeeDAO;
import com.springboot.model.Employee;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Testjdbc {
    public static void main(String[] args) {
        ApplicationContext ctx = new ClassPathXmlApplicationContext("spring.xml");
        //Step-1
        EmployeeDAO dao = ctx.getBean("dao", EmployeeDAO.class);
        //creating employee object in the bean itself
        Employee emp = ctx.getBean("emp", Employee.class);
        //Employee emp = new Employee("siva sai", "Ithanagar", 25000D);
        dao.saveEmployee(emp);
        System.out.println("Insertion is successful!!!");
    }
}
