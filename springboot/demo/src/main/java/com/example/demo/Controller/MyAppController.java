package com.example.demo.Controller;

import com.example.demo.domain.MyAppConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.PublicKey;

@RestController
public class MyAppController {
    //    @Autowired
//    private MyAppConfig myAppConfig;
//
//    @GetMapping("/getinfo")
//    public String getinfo() {
//        return myAppConfig.getName() + "-----" + myAppConfig.getAge();
//    }
    @Value("${myapp.name}")
    private String name;
    @Value("${myapp.age}")
    private String age;
    @GetMapping("/getValueInfo")
        public String getValueInfo(){
        return name+"-----"+age;
        }
}