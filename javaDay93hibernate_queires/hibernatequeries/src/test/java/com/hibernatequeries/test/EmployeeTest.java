package com.hibernatequeries.test;

import com.hibernatequeries.dao.EmployeeDao;
import com.hibernatequeries.dao.EmployeeDaoImpl;
import com.hibernatequeries.entity.Employee;


public class EmployeeTest {
    public static void main(String[] args) {
        EmployeeDao dao = new EmployeeDaoImpl();
        //Employee emp = new Employee("jaswanth", "vijayawada", 46000D);
        //Employee emp = new Employee("sarika", "Ongole", 40000D);
        /*Employee emp = new Employee("Raghavendra", "Tenali", 40000D);
        dao.saveEmployee(emp);
        System.out.println("Employee Data saved to database");
        dao.deleteEmployee(37L);
        System.out.println("Employee Delete Successfully......");
        Employee Emp = dao.getEmployee(41L);
        System.out.println(Emp);
        Emp.setName("Murthy41ChangedName");
        dao.updateEmployee(Emp);
        Emp = dao.getEmployee(41L);
        System.out.println(Emp);
        for(Employee emp: dao.getAllEmployees())
            System.out.println(emp);
        for(Employee emp: dao.getAllEmployeesBasedonSalary(45000D))
            System.out.println(emp);
        System.out.println("maximum Salary is: "+dao.getMaxSalary());
        for(Employee emp: dao.getAllEmployeesusingsql())
            System.out.println(emp);
        for(Employee emp: dao.getAllEmployeesBasedonSalaryandNameusingsql(40000D, "sarika"))
            System.out.println(emp);*/

        //getting two rows from database
        for(Object[] array: dao.getAllNameAndSalaries())
            System.out.println(array[0]+"\t"+array[1]);


    }
}
