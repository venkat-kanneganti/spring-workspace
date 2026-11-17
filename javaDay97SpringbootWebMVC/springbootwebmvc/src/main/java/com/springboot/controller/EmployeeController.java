package com.springboot.controller;

import com.springboot.dao.EmployeeDao;
import com.springboot.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeDao employeeDao;
    @RequestMapping("/showEmployees")
    public String showEmployees(Model model){
        List<Employee> ems = employeeDao.getAllEmployees();
        model.addAttribute("empsreferencingtofrontend", ems);
        return "show_employees";
    }
}
