package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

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