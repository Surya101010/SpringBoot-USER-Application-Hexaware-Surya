package com.example.SpringBootValidations.UserManagement.Repository;

import com.example.SpringBootValidations.UserManagement.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Integer> {
    Optional<User> findByUserNameAndPassword(String userName, String password);
    List<User> findByAgeGreaterThan(int age);

}
