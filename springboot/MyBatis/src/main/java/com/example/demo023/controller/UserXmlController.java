package com.example.demo023.controller;

import com.example.demo023.domain.User;
import com.example.demo023.service.UserXmlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/xml")
public class UserXmlController {

    @Autowired
    private UserXmlService userXmlService;

    @GetMapping("/user/{id}")
    public User getUser(@PathVariable("id") Integer id) {
        return userXmlService.getUserById(id);
    }

    @GetMapping("/addUser")
    public int insertUser(User user) {
        return userXmlService.insertUser(user);
    }

    @PutMapping("/updateUser")
    public int updateUser(User user) {
        return userXmlService.updateUser(user);
    }

    @GetMapping("/delUser/{id}")
    public int delUser(@PathVariable("id") Integer id) {
        return userXmlService.deleteUserById(id);
    }
}