package com.bookstore.favorite.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.bookstore.common.Result;
import com.bookstore.favorite.entity.Favorite;
import com.bookstore.favorite.mapper.FavoriteMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 收藏业务：收藏/取消收藏、查看收藏夹
 */
@Service
@RequiredArgsConstructor
public class FavoriteService {

    private final FavoriteMapper favoriteMapper;

    /**
     * 收藏/取消收藏：同一买家对同一图书只保留一条记录，重复点击即取消收藏
     */
    @Transactional
    public Result<Map<String, Object>> toggle(Long userId, String bookId) {
        LambdaQueryWrapper<Favorite> wrapper = new LambdaQueryWrapper<Favorite>()
                .eq(Favorite::getUserId, userId)
                .eq(Favorite::getBookId, bookId);

        boolean favorited;
        if (favoriteMapper.selectCount(wrapper) > 0) {
            favoriteMapper.delete(wrapper);
            favorited = false;
        } else {
            Favorite favorite = new Favorite();
            favorite.setUserId(userId);
            favorite.setBookId(bookId);
            favorite.setCreateTime(LocalDateTime.now());
            favoriteMapper.insert(favorite);
            favorited = true;
        }

        long favoriteCount = favoriteMapper.selectCount(
                new LambdaQueryWrapper<Favorite>().eq(Favorite::getBookId, bookId));

        Map<String, Object> data = new HashMap<>();
        data.put("favorited", favorited);
        data.put("favoriteCount", favoriteCount);
        return Result.success(favorited ? "收藏成功" : "已取消收藏", data);
    }

    /**
     * 收藏夹按收藏时间倒序展示（图书详情由图书商品模块接口按 bookId 联查）
     */
    public Result<List<Favorite>> list(Long userId) {
        List<Favorite> favorites = favoriteMapper.selectList(
                new LambdaQueryWrapper<Favorite>()
                        .eq(Favorite::getUserId, userId)
                        .orderByDesc(Favorite::getCreateTime));
        return Result.success("查询成功", favorites);
    }
}
