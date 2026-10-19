package com.spring.controller;

import com.spring.dao.EmployeeDao;
import com.spring.model.Employee;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
public class EmployeeController {
    @Autowired //it will maps all related object of employee dao
    //@Qualifier("dao")// to take exact bean  if we have the bean names sam
    private EmployeeDao employeeDao;

    @RequestMapping("/emps")
    public String getAllEmployees(Model model){
        List<Employee> employeeList = employeeDao.getAllEmployees();
        //we have to send this to jsp
        model.addAttribute("Emps", employeeList);
        return "show_employees";
    }
    @RequestMapping("/addEmployee")
    public String AddEmployee() {
        return "add_employee"; // corresponds to add_employee.jsp
    }
    @RequestMapping("/saveEmployee")
    // I have to take the values from browser
    public String saveEmployee(HttpServletRequest request, ModelAndView mv){
        String name = request.getParameter("name");
        String address = request.getParameter("address");
        String salary = request.getParameter("salary");
        Employee emp = new Employee(name,address,Double.valueOf(salary));
        employeeDao.saveEmployee(emp);
        return "redirect:/emps";

    }

    @RequestMapping("/deleteEmployee")
    // I have to take the values from browser
    public String deleteEmployee(HttpServletRequest request){
        String id = request.getParameter("id");
        employeeDao.deleteEmployee(Long.valueOf(id));
        return "redirect:/emps";

    }



}
