package com.example.spring_web.repositry;

import com.example.spring_web.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepositry extends JpaRepository<Student,Integer> {
}
