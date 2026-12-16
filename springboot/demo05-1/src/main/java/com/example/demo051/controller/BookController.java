package com.example.demo051.controller;

import domain.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.ArrayList;

@Controller
@RequestMapping("/book")
public class BookController {

    @RequestMapping("/message")
    public String bookMessage(Model model) {
        // 添加简单类型数据
        model.addAttribute("price", 6.66F);
        // 添加字符串类型数据
        model.addAttribute("name", "Thymeleaf 学习之路");

        // 添加对象类型数据
        Book book = new Book(1, "Java", "tom", 66F, "");
        model.addAttribute("book", book);

        // 添加集合类型数据
        ArrayList<Book> books = new ArrayList<>();
        books.add(new Book(1, "Java", "tom", 66F, ""));
        books.add(new Book(2, "Python", "rose", 77F, ""));
        books.add(new Book(3, "C", "jack", 88F, ""));
        books.add(new Book(4, "C#", "marry", 99F, ""));
        model.addAttribute("books", books);

        return "index"; // 返回视图名称
    }
}