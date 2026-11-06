package com.example.demo023.service.impl;

import com.example.demo023.domain.User;
import com.example.demo023.mapper.UserXmlMapper;
import com.example.demo023.service.UserXmlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserXmlServiceImpl implements UserXmlService {

    @Autowired
    private UserXmlMapper userXmlMapper;

    @Override
    public User getUserById(Integer userId) {
        return userXmlMapper.getUserById(userId);
    }

    @Override
    public int deleteUserById(Integer userId) {
        return userXmlMapper.deleteUserById(userId);
    }

    @Override
    public int insertUser(User user) {
        return userXmlMapper.insertUser(user);
    }

    @Override
    public int updateUser(User user) {
        return userXmlMapper.updateUser(user);
    }
}