package com.bookstore.user.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.bookstore.common.Result;
import com.bookstore.user.entity.User;
import com.bookstore.user.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
public class UserService {

    private static final BCryptPasswordEncoder PASSWORD_ENCODER = new BCryptPasswordEncoder();

    private final UserMapper userMapper;

    /**
     * 用户注册：用户名查重，密码加密后入库
     */
    public Result<Void> register(User user) {
        if (!StringUtils.hasText(user.getUsername()) || !StringUtils.hasText(user.getPassword())) {
            return Result.fail("用户名和密码不能为空");
        }

        Long count = userMapper.selectCount(
                new LambdaQueryWrapper<User>().eq(User::getUsername, user.getUsername()));
        if (count > 0) {
            return Result.fail("用户名已存在");
        }

        user.setPassword(PASSWORD_ENCODER.encode(user.getPassword()));
        userMapper.insert(user);
        return Result.success("注册成功", null);
    }
}
