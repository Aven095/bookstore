package com.bookstore.favorite.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 图书评价：与订单一一对应，保证一单一评
 */
@Data
@TableName("review")
public class Review {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 订单ID，引用订单交易模块（一单一评） */
    private Long orderId;

    /** 图书ID，引用图书商品模块 */
    private String bookId;

    /** 评价人ID，引用用户模块 */
    private Long userId;

    /** 1-5 星 */
    private Integer rating;

    private String content;

    private LocalDateTime createTime;
}
