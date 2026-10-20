package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@PropertySource("classpath:user.properties")
public class PropertySourceController {
    @Value("${name}")
    private String name;
    @Value("${age}")
    private Integer age;

    @GetMapping("/propertyTest")
    public String property() {
        return "name=" + name + ",age=" + age;
    }
}
