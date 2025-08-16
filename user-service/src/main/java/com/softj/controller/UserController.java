package com.softj.controller;

import com.softj.model.Users;
import com.softj.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.lang.*;
@RestController
@RequestMapping("/user")

public class UserController {
    @Autowired
    private UserService userService;
    //creating the user
    @PostMapping("/")
    public Users createUser(@RequestBody Users users){
       //users.setUserName("mayank");
       //users.setUserGroup("tech");
        System.out.println("post mapping");
        return userService.createUser(users);
    }

    //retrieving the all user
    @GetMapping("/")
    public List<Users> getUsers(){
        System.out.println("get mapping");
        return userService.getUsers();

    }

    //retrieving the specific user with help of id
    @GetMapping("/{id}")
    public Users getUser(@PathVariable("id") Long id){
        System.out.println(id.longValue());
        return userService.getUser(id);
    }

}
