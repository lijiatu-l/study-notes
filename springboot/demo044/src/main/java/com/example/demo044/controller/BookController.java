package com.example.demo044.controller;

import com.example.demo044.domain.Book;
import com.example.demo044.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping("/findAll")
    public List<Book> findAll() {
        // 注意书上 PageRequest.of(2, 3) 是查询第 3 页（索引为 2），每页 3 条。如果是测试第一页，建议改为 of(0, 3)
        PageRequest pageRequest = PageRequest.of(0, 3);
        Page<Book> page = bookService.getBookByPage(pageRequest);

        System.out.println("总页数: " + page.getTotalPages());
        System.out.println("总记录数: " + page.getTotalElements());
        // 从0开始记，所以加上1
        System.out.println("当前页数: " + (page.getNumber() + 1));
        System.out.println("当前记录数: " + page.getNumberOfElements());
        System.out.println("每页记录数: " + page.getSize());

        return page.getContent();
    }

    @GetMapping("/search1")
    public List<Book> search1() {
        List<Book> bs = bookService.getBooksByAuthorStartingWith("吴");
        return bs;
    }

    @GetMapping("/save")
    public void save() {
        Book book = new Book();
        book.setAuthor("鲁迅");
        book.setName("呐喊");
        book.setPrice(23F);
        bookService.addBook(book);
    }
    // 对应图 4-4-5 (预期结果：[])
    @GetMapping("/search2")
    public List<Book> search2() {
        // 书上没给代码，这里推测是查询单价大于 100 的书，因为库里最高才63，所以返回空
        List<Book> bs = bookService.getBooksByPriceGreaterThan(100F);
        return bs;
    }

    // 对应图 4-4-6 (预期结果：查询出 id=2 的西游记)
    @GetMapping("/search3")
    public List<Book> search3() {
        // 结合书上之前的代码，应该是查作者以"吴"开头的
        List<Book> bs = bookService.getBooksByAuthorStartingWith("吴");
        return bs;
    }

    // 对应图 4-4-7 (预期结果：查询出 id=4,5 的书，或者类似条件)
    @GetMapping("/search4")
    public List<Book> search4() {
        // 书上没给具体代码，为了能查出来东西，这里假设查单价大于 40 的书
        List<Book> bs = bookService.getBooksByPriceGreaterThan(40F);
        return bs;
    }

    // 对应图 4-4-8 (预期结果：查询出 id=5 的红岩)
    @GetMapping("/getMaxIdBook")
    public Book getMaxIdBook() {
        return bookService.getMaxIdBook();
    }
    
}