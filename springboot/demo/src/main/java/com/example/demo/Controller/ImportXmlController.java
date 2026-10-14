package com.example.demo.Controller;
import com.example.demo.domain.BeanXml;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ImportXmlController {
@Autowired
 private ApplicationContext applicationContext;
@GetMapping("xmlTest")
    public String xml(){
    System.out.println(applicationContext.containsBean("bean01"));
    BeanXml beanXml = applicationContext.getBean("bean01",BeanXml.class);
    return beanXml.toString();
}
}
