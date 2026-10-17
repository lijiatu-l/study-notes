package com.example.demo2.Controller;

import com.example.demo2.config.MyAppConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyAppController {
    @Autowired
    private MyAppConfig myAppConfig;
    @GetMapping("/info")
    public String info(){
        return "name: " + myAppConfig.getName() + ", age: " + myAppConfig.getAge();
    }
}
