package com.example.demo023.mapper;

import com.example.demo023.domain.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserXmlMapper {
    public User getUserById(Integer userId);
    public int deleteUserById(Integer userId);
    public int insertUser(User user);
    public int updateUser(User user);
}