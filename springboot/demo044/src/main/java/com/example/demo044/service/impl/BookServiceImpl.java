package com.example.demo044.service.impl;

import com.example.demo044.domain.Book;
import com.example.demo044.mapper.BookMapper;
import com.example.demo044.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // 新增导包

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookMapper bookMapper;

    @Override
    public void addBook(Book book) {
        bookMapper.save(book);
    }

    @Override
    public Page<Book> getBookByPage(Pageable pageable) {
        return bookMapper.findAll(pageable);
    }

    @Override
    public List<Book> getBooksByAuthorStartingWith(String author) {
        return bookMapper.getBooksByAuthorStartingWith(author);
    }

    @Override
    public List<Book> getBooksByPriceGreaterThan(Float price) {
        return bookMapper.getBooksByPriceGreaterThan(price);
    }

    @Override
    public Book getMaxIdBook() {
        return bookMapper.getMaxIdBook();
    }

    @Override
    public List<Book> getBookByIdAndAuthor(String author, Integer id) {
        return bookMapper.getBookByIdAndAuthor(author, id);
    }

    @Override
    public List<Book> getBookByIdAndName(String name, Integer id) {
        return bookMapper.getBookByIdAndName(name, id);
    }

    @Override
    @Transactional // 新增事务注解
    public void updateBookName(Long id, String bookName) { // 返回值改为 void
        bookMapper.updateBookName(id, bookName);
    }
}