package com.example.demo023.mapper;

import com.example.demo023.domain.User; // 假设实体类在这个包下
import org.apache.ibatis.annotations.*;

@Mapper
public interface UserMapper {

    @Select("select * from user where user_id = #{userId}")
    public User getUserById(Integer userId);

    @Delete("delete from user where user_id = #{userId}")
    public int deleteUserById(Integer userId);

    // 使用数据库自动生成的主键，并声明主键
    // 注意：@Options 应该加在 @Insert 方法上
    @Options(useGeneratedKeys = true, keyProperty = "userId")
    @Insert("INSERT INTO user(user_name, nick_name, email, phone, password) " +
            "VALUES (#{userName}, #{nickName}, #{email}, #{phone}, #{password})")
    public int insertUser(User user);

    @Update("update user set nick_name = #{nickName} where user_id = #{userId}")
    public int updateUser(User user);
}