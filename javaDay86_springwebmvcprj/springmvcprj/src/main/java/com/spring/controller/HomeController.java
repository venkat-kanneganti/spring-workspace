package com.spring.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Controller
public class HomeController {
    @RequestMapping("/say")
    public ModelAndView sayHello(){
        //Instead of writing this path in every method we write in day86-servlet.xml with class called InternalResourceResolver
        //ModelAndView mv = new ModelAndView("/WEB-INF/views/hello.jsp");
        ModelAndView mv = new ModelAndView("hello");
        return mv;
    }

    @RequestMapping("/showDate")
    public ModelAndView showDate(){
        //creating date
        Date date = new Date();
        //to send date data to xml at the end we have to pass that object
        //"/WEB-INF/views/show_Date.jsp" to access the date data we have to give a key called abc to access
        //spring will automatically create abc setter
        String name ="venkat";
        //Instead of writing this path in every method we write in day86-servlet.xml with class called InternalResourceResolver
        //ModelAndView mv = new ModelAndView("/WEB-INF/views/show_Date.jsp","abc",date);
        ModelAndView mv = new ModelAndView("show_Date");
                               //(or)
        //ModelAndView mv = new ModelAndView();
        //mv.setViewName("/WEB-INF/views/show_Date.jsp");
        mv.addObject("abc", date);
        mv.addObject("xyz", name);
        return mv;
    }

    @RequestMapping("/showDate1")
    public ModelAndView showDate1(HttpServletRequest request){
        //we can create ModelandView object like this by default it creates object this class is used at when we use both view and object
    //public ModelAndView showDate1(ModelAndView mv){
        Map<String, Object> data = new HashMap<>();
        Date date = new Date();
        String name = "venkat";
        data.put("date", date);
        data.put("name", name);
        ModelAndView mv = new ModelAndView();
        //Instead of writing this path in every method we write in day86-servlet.xml with class called InternalResourceResolver
        mv.setViewName("show_Date1");
        //passing data to jsp page
        mv.addObject("data", data);
        //mv.addObject(), request.setAttribute() both are same but  request.setAttribute() is traditional old method instead how spring internally do
        //using mv.addobject()
        request.setAttribute("dsadafs", "dasddff");
        return mv;
    }

    @RequestMapping("/showDate2")
    //here we are injecting Model in method instead of using ModelandView
    public String showDate2(Model model){
        Map<String, Object> data = new HashMap<>();
        Date date = new Date();
        String name = "getting data by only using Model";
        data.put("date", date);
        data.put("name", name);
        model.addAttribute("data", data);
        //giving view
        return "show_Date1";
    }
}
