package com.music.musicdemob.common;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;

/**
 * 统一返回结果
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Result<T> implements Serializable {

    /** 状态码 */
    private Integer code;

    /** 返回消息 */
    private String message;

    /** 返回数据 */
    private T data;

    /**
     * 成功（无数据）
     */
    public static <T> Result<T> success() {
        return of(ResultCode.SUCCESS, null);
    }

    /**
     * 成功（有数据）
     */
    public static <T> Result<T> success(T data) {
        return of(ResultCode.SUCCESS, data);
    }

    /**
     * 成功（自定义消息）
     */
    public static <T> Result<T> success(String message, T data) {
        return new Result<>(ResultCode.SUCCESS.getCode(), message, data);
    }

    /**
     * 失败（默认错误）
     */
    public static <T> Result<T> fail() {
        return of(ResultCode.BUSINESS_ERROR, null);
    }

    /**
     * 失败（自定义消息）
     */
    public static <T> Result<T> fail(String message) {
        return new Result<>(ResultCode.BUSINESS_ERROR.getCode(), message, null);
    }

    /**
     * 失败（自定义状态码）
     */
    public static <T> Result<T> fail(Integer code, String message) {
        return new Result<>(code, message, null);
    }

    /**
     * 失败（枚举状态码）
     */
    public static <T> Result<T> fail(ResultCode resultCode) {
        return of(resultCode, null);
    }

    /**
     * 失败（枚举状态码 + 自定义消息）
     */
    public static <T> Result<T> fail(ResultCode resultCode, String message) {
        return new Result<>(resultCode.getCode(), message, null);
    }

    /**
     * 根据枚举返回（无数据）
     */
    public static <T> Result<T> of(ResultCode resultCode) {
        return of(resultCode, null);
    }

    /**
     * 根据枚举返回（有数据）
     */
    public static <T> Result<T> of(ResultCode resultCode, T data) {
        return new Result<>(resultCode.getCode(), resultCode.getMessage(), data);
    }

    /**
     * 自定义返回
     */
    public static <T> Result<T> of(Integer code, String message, T data) {
        return new Result<>(code, message, data);
    }
}
