package com.softj.service;

import com.softj.model.Users;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public interface UserService {
    Users createUser(Users user);
    List<Users> getUsers();

    Users getUser(Long id);
}
