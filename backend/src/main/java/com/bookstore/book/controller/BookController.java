package com.bookstore.book.controller;

import com.bookstore.book.entity.Book;
import com.bookstore.book.service.BookService;
import com.bookstore.common.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/book")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    /**
     * 图书列表
     * GET /api/book/list
     */
    @GetMapping("/list")
    public Result<List<Book>> list() {
        return bookService.listAll();
    }
}
