package com.bookstore.book.service;

import com.bookstore.book.entity.Book;
import com.bookstore.book.mapper.BookMapper;
import com.bookstore.common.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookMapper bookMapper;

    /**
     * 查询全部图书
     */
    public Result<List<Book>> listAll() {
        List<Book> books = bookMapper.selectList(null);
        return Result.success("查询成功", books);
    }
}
