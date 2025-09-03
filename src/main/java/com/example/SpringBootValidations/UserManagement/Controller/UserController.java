package com.example.SpringBootValidations.UserManagement.Controller;

import com.example.SpringBootValidations.UserManagement.Entity.User;
import com.example.SpringBootValidations.UserManagement.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    @PostMapping
    public ResponseEntity<String> createStudent(@Valid @RequestBody User user) {
        userService.createUser(user);
        return new ResponseEntity<String>("user created successfully", HttpStatus.CREATED);
    }
    @PostMapping("/verify")
    public ResponseEntity<String> verifupassword(@Valid @RequestBody User user) {
        if (userService.verifyPassword(user.getUserId(), user.getPassword(),user.getUserName())) {
            return new ResponseEntity<String>("user is valid", HttpStatus.OK);
        }
        else{
            return new ResponseEntity<String>("user is invalid", HttpStatus.NON_AUTHORITATIVE_INFORMATION);
        }
    }
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User user) {
        Boolean isValid = userService.loginUser(user.getUserName(), user.getPassword());
        if (isValid) {
            return ResponseEntity.ok("Login successful! Welcome " + user.getUserName());
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid username or password");
        }
    }
    @GetMapping("/age")
    public  ResponseEntity<List<User>> getUSER(@RequestBody User user){
        List<User> getuser = userService.verifyAgeandreturn(user.getAge());
        return  new ResponseEntity<>(getuser, HttpStatus.OK);
    }
}
