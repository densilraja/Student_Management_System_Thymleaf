package com.jsp.Thymleaf_Demo.cotroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.jsp.Thymleaf_Demo.entity.Student;
import com.jsp.Thymleaf_Demo.service.StudentService;

@Controller
public class StudentController {

    @Autowired
    private StudentService service;

    @GetMapping("/")
    public String insert(Model model){
        Student student = new Student();
        model.addAttribute("student", student);
        return "register.html";
    }

    @PostMapping("/save")
    public String saveStudent(Student student){
        service.insert(student);
        return "success.html";
    }

    @GetMapping("/fetch")
    public String fetch(Model model){
        List<Student> all = service.fetch();
        model.addAttribute("std", all);
        return "fetch.html";
    }
}
