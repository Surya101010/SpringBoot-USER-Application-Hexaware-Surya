package com.example.SpringBootValidations.UserManagement.Service;

import com.example.SpringBootValidations.UserManagement.Entity.User;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


public interface UserService {
    User createUser(User user);
    Boolean verifyPassword(int userId,String password,String username);

    Boolean loginUser(String userName, String password);
    List<User> verifyAgeandreturn(int Age);
}
