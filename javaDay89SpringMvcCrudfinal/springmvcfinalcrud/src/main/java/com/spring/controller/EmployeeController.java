package com.spring.controller;

import com.spring.dao.EmployeeDao;
import com.spring.model.Employee;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
public class EmployeeController {
    @Autowired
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

    @RequestMapping("/editEmployee")
    // I have to take the values from browser
    public String editEmployee(HttpServletRequest request, Model model){
        String id = request.getParameter("id");
        Employee emp = employeeDao.editEmployee(Long.valueOf(id));
        model.addAttribute("emp", emp);
        return "update_employee";

    }

    @RequestMapping("/updateEmployee")
    // I have to take the values from browser
    public String updateEmployee(HttpServletRequest request, ModelAndView mv){
        String id = request.getParameter("id");
        String name = request.getParameter("name");
        String address = request.getParameter("address");
        String salary = request.getParameter("salary");
        Employee emp = new Employee(Long.valueOf(id),name,address,Double.valueOf(salary));
        employeeDao.updateEmployee(emp);
        return "redirect:/emps";

    }



}
