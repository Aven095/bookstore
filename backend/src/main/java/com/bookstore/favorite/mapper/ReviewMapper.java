package com.bookstore.favorite.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bookstore.favorite.entity.Review;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface ReviewMapper extends BaseMapper<Review> {

    /**
     * 图书平均评分
     */
    @Select("SELECT AVG(rating) FROM review WHERE book_id = #{bookId}")
    Double selectAvgRating(@Param("bookId") String bookId);
}
