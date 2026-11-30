package com.bookstore.favorite.controller;

import com.bookstore.common.Result;
import com.bookstore.favorite.entity.Review;
import com.bookstore.favorite.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 评价接口
 */
@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    /**
     * 提交评价
     * POST /api/reviews
     */
    @PostMapping
    public Result<Review> submit(@RequestBody Map<String, Object> body) {
        Long userId = Long.valueOf(String.valueOf(body.getOrDefault("userId", 1)));
        Long orderId = body.get("orderId") == null ? null : Long.valueOf(String.valueOf(body.get("orderId")));
        String bookId = body.get("bookId") == null ? null : String.valueOf(body.get("bookId"));
        Integer rating = Integer.valueOf(String.valueOf(body.get("rating")));
        String content = String.valueOf(body.getOrDefault("content", ""));
        return reviewService.submit(userId, orderId, bookId, rating, content);
    }

    /**
     * 图书评价列表与评分统计
     * GET /api/reviews/book/{bookId}
     */
    @GetMapping("/book/{bookId}")
    public Result<Map<String, Object>> listByBook(@PathVariable String bookId) {
        return reviewService.listByBook(bookId);
    }
}
