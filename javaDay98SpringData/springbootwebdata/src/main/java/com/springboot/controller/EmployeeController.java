package com.springboot.controller;

import com.springboot.entity.Employee;
import com.springboot.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeRepository employeeRepository;

    @RequestMapping("/showAll")
    public String showAllEmployees(Model model){
        List<Employee> emp = employeeRepository.findAll();
        model.addAttribute("emps",emp);
        return "home";

    }
}
