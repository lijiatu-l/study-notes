package com.example.demo023.service;

import com.example.demo023.domain.User;

public interface UserXmlService {
    public User getUserById(Integer userId);
    public int deleteUserById(Integer userId);
    public int insertUser(User user);
    public int updateUser(User user);
}