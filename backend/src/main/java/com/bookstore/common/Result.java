package com.bookstore.common;

/**
 * 统一接口返回结果
 */
public record Result<T>(int code, String message, T data) {

    public static <T> Result<T> success(String message, T data) {
        return new Result<>(200, message, data);
    }

    public static <T> Result<T> fail(String message) {
        return new Result<>(400, message, null);
    }
}
