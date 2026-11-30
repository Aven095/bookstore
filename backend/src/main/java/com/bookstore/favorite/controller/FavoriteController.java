package com.bookstore.favorite.controller;

import com.bookstore.common.Result;
import com.bookstore.favorite.entity.Favorite;
import com.bookstore.favorite.service.FavoriteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 收藏接口
 */
@RestController
@RequestMapping("/api/favorites")
@RequiredArgsConstructor
public class FavoriteController {

    private final FavoriteService favoriteService;

    /**
     * 收藏/取消收藏
     * POST /api/favorites/toggle?userId=1
     */
    @PostMapping("/toggle")
    public Result<Map<String, Object>> toggle(@RequestParam(defaultValue = "1") Long userId,
                                              @RequestBody Map<String, Object> body) {
        String bookId = String.valueOf(body.get("bookId"));
        return favoriteService.toggle(userId, bookId);
    }

    /**
     * 收藏夹列表
     * GET /api/favorites?userId=1
     */
    @GetMapping
    public Result<List<Favorite>> list(@RequestParam(defaultValue = "1") Long userId) {
        return favoriteService.list(userId);
    }
}
