package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController
public class UserController {

    @Autowired
    JdbcTemplate jdbcTemplate;

    // 1. 查询用户列表
    @GetMapping("/userlist")
    public List<Map<String, Object>> userList() {
        String sql = "select * from user";
        List<Map<String, Object>> users = jdbcTemplate.queryForList(sql);
        return users;
    }

    // 2. 新增用户
    @GetMapping("/addUser")
    public String addUser() {
        String sql = "INSERT INTO user (user_name, nick_name, email, phone, password) VALUES ('tianqi', '田七', '123456789@qq.com', '12345678900', '123456')";
        int n = jdbcTemplate.update(sql);
        return n > 0 ? "新增成功" : "新增失败";
    }

    // 3. 修改用户
    @GetMapping("/updateUser")
    public String updateUser() {
        String sql = "update user set user_name = '张三1' where user_id = 1";
        int n = jdbcTemplate.update(sql);
        return n > 0 ? "修改成功" : "修改失败";
    }

    // 4. 删除用户
    @GetMapping("/deleteUser")
    public String deleteUser() {
        String sql = "delete from user where user_id = 5";
        int n = jdbcTemplate.update(sql);
        return n > 0 ? "删除成功" : "删除失败";
    }
}
