package com.example.spring_web.service;

import com.example.spring_web.entity.Student;

import java.util.List;

public interface StudentService {

    public Student addStudent(Student student);
    public List<Student> getAllStudent();
    public Student findById(int id);
    public Student updateStudent(Student student);
}
