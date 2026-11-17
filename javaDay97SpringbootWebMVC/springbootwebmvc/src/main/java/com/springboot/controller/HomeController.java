package com.springboot.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller // Use @Controller instead of @RestController for views
public class HomeController {

    @RequestMapping("/home")
    public String home(){
        return "home"; // Resolves to /WEB-INF/jsp/home.jsp (depending on config)
    }
    @RequestMapping("/emp")
    public ModelAndView employee(ModelAndView mv){
        //we dont create using new create as parameter
        //ModelAndView mv = new ModelAndView("employee");
        mv.setViewName("employee");
        return mv;
    }
    @RequestMapping("/displayName")
    public String displayName(HttpServletRequest request, Model model){
        //we need request object to enter name in the browser
        String name = request.getParameter("first_name");
        //so we add model here to get this name in browser we add the name in jsp
        model.addAttribute("accesingnametobrowser",name);
        return "hello";
    }
}