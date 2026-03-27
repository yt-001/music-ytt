package com.music.musicdemob.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * 业务异常
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class BusinessException extends RuntimeException {

    /** 状态码 */
    private Integer code;

    /** 错误消息 */
    private String message;

    public BusinessException(String message) {
        super(message);
        this.code = 500;
        this.message = message;
    }
}
