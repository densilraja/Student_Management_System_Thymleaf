package com.jsp.Thymleaf_Demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.Thymleaf_Demo.entity.Student;
import com.jsp.Thymleaf_Demo.repository.StudentRepo;

@Service
public class StudentService {
    
    @Autowired
    private StudentRepo repo;

    public Student insert(Student student){
        return repo.save(student);
    }

    public List<Student> fetch(){
        return repo.findAll();
    }
}
