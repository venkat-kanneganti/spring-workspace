package com.spring.controller;

import com.spring.dao.EmployeeDao;
import com.spring.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
public class EmployeeController {
    @Autowired //it will maps all related object of employee dao
    @Qualifier("dao")// to take exact bean  if we have the bean names sam
    private EmployeeDao employeeDao;

    @RequestMapping("/emps")
    public String getAllEmployees(Model model){
        List<Employee> employeeList = employeeDao.getAllEmployees();
        //we have to send this to jsp
        model.addAttribute("Emps", employeeList);
        return "show_employees";
    }
}
