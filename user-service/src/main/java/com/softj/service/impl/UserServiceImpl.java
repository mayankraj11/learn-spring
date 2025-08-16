package com.softj.service.impl;

import com.softj.model.Users;
import com.softj.repository.UserRepository;
import com.softj.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;
    public Users createUser(Users user){
        System.out.println("creating user"+user);
        return userRepository.save(user);
    }
    public List<Users> getUsers(){
        System.out.println("getting user");
        return userRepository.findAll();
    }
    public Users getUser(Long id){
        System.out.println("getting user by id");
        return userRepository.findById(id).get();
    }
}
