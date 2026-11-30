package com.bookstore.book.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 图书实体
 */
@Data
@TableName("book")
public class Book {

    @TableId(type = IdType.INPUT)
    private String bookId;

    private String sellerId;

    private String title;

    private String author;

    private Double price;

    private String conditionLevel;

    private String description;

    private String status;
}
