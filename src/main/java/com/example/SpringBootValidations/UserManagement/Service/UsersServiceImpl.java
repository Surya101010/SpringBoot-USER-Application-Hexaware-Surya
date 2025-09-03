package com.example.SpringBootValidations.UserManagement.Service;

import com.example.SpringBootValidations.UserManagement.Entity.User;
import com.example.SpringBootValidations.UserManagement.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsersServiceImpl implements UserService{
    private UserRepository userRepo;

    public UsersServiceImpl(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public UserRepository getUserRepo() {
        return userRepo;
    }

    public void setUserRepo(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public User createUser(User user) {
        return userRepo.save(user);
    }

    @Override
    public Boolean verifyPassword(int userId,String pass,String username) {
        Optional<User>optionalid =userRepo.findById(userId);
        return (optionalid.get().getPassword().equals(pass) && optionalid.get().getUserName().equals(username));
    }

    @Override
    public Boolean loginUser(String userName, String password) {
        return userRepo.findByUserNameAndPassword(userName, password).isPresent();
    }

    @Override
    public List<User> verifyAgeandreturn(int Age) {
         return userRepo.findByAgeGreaterThan(Age);
    }
}
