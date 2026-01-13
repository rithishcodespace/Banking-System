package com.bank.service;

import com.bank.entity.User;
import com.bank.repository.UserRepository;

public class UserService {

    private UserRepository userRepository = new UserRepository();

    public void printUsers(){
        userRepository.printUsers();
    }

    public User login(String username, String password){
        return userRepository.login(username,password);
    }
}
