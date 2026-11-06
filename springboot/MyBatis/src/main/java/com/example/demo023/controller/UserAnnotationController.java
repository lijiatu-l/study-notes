package com.example.demo023.controller;

import com.example.demo023.domain.User;
import com.example.demo023.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/annotation")
public class UserAnnotationController {

    @Autowired
    private UserMapper userMapper;

    @GetMapping("/user/{id}")
    public User getUser(@PathVariable("id") Integer id) {
        return userMapper.getUserById(id);
    }

    @GetMapping("/addUser")
    public int insertUser(User user) {
        return userMapper.insertUser(user);
    }

    @PutMapping("/updateUser")
    public int updateUser(User user) {
        return userMapper.updateUser(user);
    }

    @GetMapping("/delUser/{id}")
    public int delUser(@PathVariable("id") Integer id) {
        return userMapper.deleteUserById(id);
    }
}