package com.beauty.common;

import lombok.Getter;

/**
 * 业务异常类
 * 用于封装业务逻辑错误
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Getter
public class BusinessException extends RuntimeException {

    /**
     * 错误码
     */
    private final int errorCode;

    /**
     * 构造函数
     *
     * @param message 错误消息
     */
    public BusinessException(String message) {
        super(message);
        this.errorCode = Result.BUSINESS_ERROR_CODE;
    }

    /**
     * 构造函数
     *
     * @param errorCode 错误码
     * @param message 错误消息
     */
    public BusinessException(int errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    /**
     * 构造函数
     *
     * @param message 错误消息
     * @param cause 原始异常
     */
    public BusinessException(String message, Throwable cause) {
        super(message, cause);
        this.errorCode = Result.BUSINESS_ERROR_CODE;
    }
}
