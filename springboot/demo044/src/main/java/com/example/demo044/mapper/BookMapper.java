package com.example.demo044.mapper;

import com.example.demo044.domain.Book;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookMapper extends JpaRepository<Book, Integer> {

    // 查询作者以某个字符开始的所有书 (方法名命名规范)
    List<Book> getBooksByAuthorStartingWith(String author);

    // 查询单价大于某个值的所有书 (方法名命名规范)
    List<Book> getBooksByPriceGreaterThan(Float price);

    // 使用本地 SQL (nativeQuery = true) 查询 ID 最大的书
    @Query(value = "select * from book where id = (select max(id) from book)", nativeQuery = true)
    Book getMaxIdBook();

    // 使用 JPQL 查询 (根据作者和ID)
    @Query("select b from Book b where b.id > :id and b.author = :author")
    List<Book> getBookByIdAndAuthor(@Param("author") String author, @Param("id") Integer id);

    // 使用 JPQL 查询 (根据ID和名称模糊查询，注意参数顺序)
    @Query("select b from Book b where b.id < ?2 and b.name like %?1%")
    List<Book> getBookByIdAndName(String name, Integer id);

    // 修改操作，必须加上 @Modifying 和事务 (事务通常在 Service 层加，这里书上没写 Service 层的注解，可以保留原样)
    @Modifying
    @Transactional // 增删改操作需要加事务注解，或者在 Service 方法上加
    @Query("update Book b set b.name = :name where b.id = :id")
    void updateBookName(@Param("id") Long id, @Param("name") String bookName);
}