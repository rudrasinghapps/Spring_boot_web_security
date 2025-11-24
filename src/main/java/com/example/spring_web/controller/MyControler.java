package com.example.spring_web.controller;

import com.example.spring_web.entity.Student;
import com.example.spring_web.service.StudentServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MyControler {

    @Autowired
    StudentServiceImpl service;

    @GetMapping("/test")
    public String openRegisterPage() {
        return "Rudra pratap Singh server restart test";
    }

    @GetMapping("/admin")
    public String adminAccess() {
        return "access by admin";
    }

    @GetMapping("/csrf")
    public CsrfToken csrfToken(HttpServletRequest request) {
        return (CsrfToken) request.getAttribute("_csrf");
    }



    @PostMapping("/student")
    public Student addStudent(@RequestBody Student student) {
        return   service.addStudent(student);
    }

    @GetMapping("/student")
    public List<Student> getAllStudent() {
        return   service.getAllStudent();
    }

    @GetMapping("/student/{id}")
    public Student getById(@PathVariable int id){
       return service.findById(id);
    }

    @PutMapping("/student")
    public Student updateStudent(@RequestBody Student student){
        return  service.updateStudent(student);
    }








}
