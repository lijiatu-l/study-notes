package com.example.demo044.service;

import com.example.demo044.domain.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface BookService {
    // 增加图书
    void addBook(Book book);

    // 分页查询
    Page<Book> getBookByPage(Pageable pageable);

    // 查询作者以某个字符开始的所有书
    List<Book> getBooksByAuthorStartingWith(String author);

    // 查询单价大于某个值的所有书
    List<Book> getBooksByPriceGreaterThan(Float price);

    // 查询 ID 最大的书
    Book getMaxIdBook();

    // 根据作者和ID查询
    List<Book> getBookByIdAndAuthor(String author, Integer id);

    // 根据ID和名称查询
    List<Book> getBookByIdAndName(String name, Integer id);

    // 更新书名
    Book updateBookName(Long id, String bookName);
}