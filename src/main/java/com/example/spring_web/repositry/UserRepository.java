package com.example.spring_web.repositry;

import com.example.spring_web.entity.MyUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface UserRepository extends JpaRepository<MyUser,Integer> {

    Optional<MyUser> findByUserName(String userName);
}
