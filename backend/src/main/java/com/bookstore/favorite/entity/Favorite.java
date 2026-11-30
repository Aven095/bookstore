package com.bookstore.favorite.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 收藏记录：同一买家对同一图书只保留一条有效记录
 */
@Data
@TableName("favorite")
public class Favorite {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 买家ID，引用用户模块 */
    private Long userId;

    /** 图书ID，引用图书商品模块 */
    private String bookId;

    private LocalDateTime createTime;
}
