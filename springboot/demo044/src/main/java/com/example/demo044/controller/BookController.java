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
    @GetMapping("/search2")
    public List<Book> search2() {
        List<Book> bs = bookService.getBooksByPriceGreaterThan(100F);
        return bs;
    }

    @GetMapping("/search3")
    public List<Book> search3() {
        List<Book> bs = bookService.getBooksByAuthorStartingWith("吴");
        return bs;
    }

    @GetMapping("/search4")
    public List<Book> search4() {
        List<Book> bs = bookService.getBooksByPriceGreaterThan(40F);
        return bs;
    }

    @GetMapping("/getMaxIdBook")
    public Book getMaxIdBook() {
        return bookService.getMaxIdBook();
    }
    @GetMapping("/updateBookName")
    public void updateBookName(Long id, String bookName) {
        // 按照图 4-4-9 的测试，Apifox 发起请求时可以带上参数，例如 /book/updateBookName?id=1&bookName=红楼梦2
        bookService.updateBookName(id, bookName);
    }

}