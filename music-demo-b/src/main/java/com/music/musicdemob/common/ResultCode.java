package com.music.musicdemob.common;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 返回状态码枚举
 */
@Getter
@AllArgsConstructor
public enum ResultCode {

    /** 成功 */
    SUCCESS(200, "操作成功"),

    /** 客户端错误 */
    BAD_REQUEST(400, "请求参数错误"),
    UNAUTHORIZED(401, "未授权，请登录"),
    FORBIDDEN(403, "没有权限访问"),
    NOT_FOUND(404, "资源不存在"),

    /** 服务端错误 */
    INTERNAL_ERROR(500, "服务器内部错误"),
    SERVICE_UNAVAILABLE(503, "服务暂不可用"),

    /** 业务错误 */
    BUSINESS_ERROR(600, "业务处理失败"),
    DATA_EXISTS(601, "数据已存在"),
    DATA_NOT_EXISTS(602, "数据不存在"),
    LOGIN_ERROR(603, "用户名或密码错误"),
    ACCOUNT_DISABLED(604, "账号已被禁用"),
    TOKEN_EXPIRED(605, "Token已过期"),
    USERNAME_EXISTS(606, "用户名已存在");

    /** 状态码 */
    private final Integer code;

    /** 返回消息 */
    private final String message;
}
