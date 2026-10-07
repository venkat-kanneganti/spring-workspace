import com.springboot.dao.EmployeeDaoImpl;
import com.springboot.model.Employee;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestEmployee {
    public static void main(String[] args) {
        ApplicationContext ctx = new ClassPathXmlApplicationContext("spring.xml");
        EmployeeDaoImpl crudOperation = ctx.getBean("dao", EmployeeDaoImpl.class);
        //to save employee
        Employee emp = ctx.getBean("empSave", Employee.class);
        crudOperation.saveEmployee(emp);
        System.out.println("Inserted data successfully in database");
        //to update Employee
        Employee emp1 = ctx.getBean("empUpdate", Employee.class);
        crudOperation.updateEmployee(emp);
        System.out.println(+emp.getId()+"Data Updated successfully");
        //to delete employee record
        Employee emp2 = ctx.getBean("empDelete", Employee.class);
        crudOperation.deleteEmployee(emp.getId());
        System.out.println(+emp.getId()+"Data Deleted successfully");
    }
}
