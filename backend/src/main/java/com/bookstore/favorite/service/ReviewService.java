package com.bookstore.favorite.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.bookstore.common.Result;
import com.bookstore.favorite.entity.Review;
import com.bookstore.favorite.mapper.ReviewMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 评价业务：提交评价、查看评价、评分统计
 */
@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewMapper reviewMapper;

    /**
     * 提交评价：校验评分与内容，保证一单一评，评分统计实时重算
     */
    @Transactional
    public Result<Review> submit(Long userId, Long orderId, String bookId, Integer rating, String content) {
        if (!StringUtils.hasText(bookId)) {
            return Result.fail("缺少图书编号");
        }
        if (rating == null || rating < 1 || rating > 5) {
            return Result.fail("请选择1至5星评分");
        }
        if (!StringUtils.hasText(content) || content.trim().length() < 10) {
            return Result.fail("评价内容不能少于10个字");
        }
        // 一单一评：同一订单只允许一条评价（订单归属与完成态校验待订单交易模块合入后补充）
        if (orderId != null) {
            Long count = reviewMapper.selectCount(
                    new LambdaQueryWrapper<Review>().eq(Review::getOrderId, orderId));
            if (count > 0) {
                return Result.fail("该订单已经评价过了");
            }
        }

        Review review = new Review();
        review.setOrderId(orderId);
        review.setBookId(bookId);
        review.setUserId(userId);
        review.setRating(rating);
        review.setContent(content.trim());
        review.setCreateTime(LocalDateTime.now());
        reviewMapper.insert(review);
        return Result.success("评价成功", review);
    }

    /**
     * 图书详情页的评价列表与评分统计
     */
    public Result<Map<String, Object>> listByBook(String bookId) {
        List<Review> reviews = reviewMapper.selectList(
                new LambdaQueryWrapper<Review>()
                        .eq(Review::getBookId, bookId)
                        .orderByDesc(Review::getCreateTime));
        Double avg = reviewMapper.selectAvgRating(bookId);

        Map<String, Object> data = new HashMap<>();
        data.put("reviews", reviews);
        data.put("avgRating", avg == null ? 0.0 : Math.round(avg * 10) / 10.0);
        data.put("reviewCount", reviews.size());
        return Result.success("查询成功", data);
    }
}
