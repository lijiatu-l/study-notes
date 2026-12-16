package com.example.demo052.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/aaa")
public class IndexController {

    @RequestMapping("/m1")
    public String methodOne(HttpServletRequest request) {
        return "test";
    }
}