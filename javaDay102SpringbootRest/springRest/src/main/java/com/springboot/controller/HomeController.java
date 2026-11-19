package com.springboot.controller;

import com.springboot.model.Student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class HomeController {

    //The method is returning something so we use @getmapping
    //@RequestMapping("/sayHello")
    @GetMapping("/sayHello")
    public String sayHello(){
        return "Hi, How are You?";
    }
    //to get the student data
    @GetMapping("/showStudent")
    public Student showStudent(){
        return new Student(1L, "surendra", "reddy");
    }
    //to get the students data
    @GetMapping("/showAllStudents")
    public List<Student> showAllStudent(){
        return getAllStudents();
    }

    private List<Student> getAllStudents() {
        List<Student> studentList = new ArrayList<>();
        studentList.add(new Student(2L, "Soumya","vejandla"));
        studentList.add(new Student(3L, "Saranya","vantara"));
        studentList.add(new Student(4L, "Haranya","Ambani"));
        studentList.add(new Student(5L, "Soujanya","adani"));
        return studentList;
    }


}
