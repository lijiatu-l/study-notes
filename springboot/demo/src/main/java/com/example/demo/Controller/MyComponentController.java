package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyComponentController {
    @Autowired
    private ApplicationContext applicationContext;
    @GetMapping("myComponentTest")
    public String[] myComponent() {
        String [] beanDefinitionNames = applicationContext.getBeanDefinitionNames();
        for(String name:beanDefinitionNames){
            System.out.println(name);
        }
        return beanDefinitionNames;
    }
}
