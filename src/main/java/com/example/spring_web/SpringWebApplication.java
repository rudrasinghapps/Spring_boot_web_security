package com.example.spring_web;

import com.example.spring_web.entity.MyUser;
import com.example.spring_web.repositry.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringWebApplication implements CommandLineRunner {
    @Autowired
    UserRepository repository;

	public static void main(String[] args) {
		SpringApplication.run(SpringWebApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        MyUser u1 = new MyUser(1, "rudra", "1234", "USER");
        MyUser u2 = new MyUser(2, "sri", "12345", "ADMIN");
       // repository.save(u1);
       // repository.save(u2);
    }
}
