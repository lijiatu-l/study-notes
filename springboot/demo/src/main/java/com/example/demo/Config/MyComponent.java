package com.example.demo.Config;

import com.example.demo.domain.BeanXml;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MyComponent {
    @Bean("bean02")
    public BeanXml bean02() {
        return new BeanXml();
    }
}
