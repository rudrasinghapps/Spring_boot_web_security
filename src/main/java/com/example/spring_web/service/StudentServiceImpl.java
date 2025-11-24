package com.example.spring_web.service;

import com.example.spring_web.entity.Student;
import com.example.spring_web.repositry.StudentRepositry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    StudentRepositry repositry;


    @Override
    public Student addStudent(Student student) {
        repositry.save(student);
        return student;
    }

    @Override
    public List<Student> getAllStudent() {
        return repositry.findAll();
    }

    @Override
    public Student findById(int id) {
         Optional<Student> student = repositry.findById(id);
         return student.orElse(null);
    }

    @Override
    public Student updateStudent(Student student) {
        return  repositry.save(student);
    }
}
