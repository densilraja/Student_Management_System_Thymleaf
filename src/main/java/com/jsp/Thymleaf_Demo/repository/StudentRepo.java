package com.jsp.Thymleaf_Demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.Thymleaf_Demo.entity.Student;

public interface StudentRepo extends JpaRepository<Student, Integer>{
    
}
