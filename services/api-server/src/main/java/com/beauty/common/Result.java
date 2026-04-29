package com.beauty.common;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 统一返回结果封装类
 * 所有API返回值都使用此格式
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class Result<T> implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 成功状态码
     */
    public static final int SUCCESS_CODE = 200;

    /**
     * 业务错误码
     */
    public static final int BUSINESS_ERROR_CODE = 400;

    /**
     * 未授权错误码
     */
    public static final int UNAUTHORIZED_CODE = 401;

    /**
     * 禁止访问错误码
     */
    public static final int FORBIDDEN_CODE = 403;

    /**
     * 服务器错误码
     */
    public static final int SERVER_ERROR_CODE = 500;

    /**
     * 返回状态码
     */
    private int code;

    /**
     * 返回消息
     */
    private String message;

    /**
     * 返回数据
     */
    private T data;

    /**
     * 时间戳
     */
    private long timestamp;

    /**
     * 私有构造函数，使用静态工厂方法
     */
    private Result() {
        this.timestamp = System.currentTimeMillis();
    }

    /**
     * 创建成功结果
     *
     * @param data 返回数据
     * @param <T> 数据类型
     * @return 成功结果
     */
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(SUCCESS_CODE);
        result.setMessage("操作成功");
        result.setData(data);
        return result;
    }

    /**
     * 创建成功结果（无数据）
     *
     * @param <T> 数据类型
     * @return 成功结果
     */
    public static <T> Result<T> success() {
        return success(null);
    }

    /**
     * 创建成功结果（带自定义消息）
     *
     * @param data 返回数据
     * @param message 成功消息
     * @param <T> 数据类型
     * @return 成功结果
     */
    public static <T> Result<T> success(T data, String message) {
        Result<T> result = new Result<>();
        result.setCode(SUCCESS_CODE);
        result.setMessage(message);
        result.setData(data);
        return result;
    }

    /**
     * 创建业务错误结果
     *
     * @param message 错误消息
     * @param <T> 数据类型
     * @return 业务错误结果
     */
    public static <T> Result<T> businessError(String message) {
        Result<T> result = new Result<>();
        result.setCode(BUSINESS_ERROR_CODE);
        result.setMessage(message);
        return result;
    }

    /**
     * 创建未授权错误结果
     *
     * @param message 错误消息
     * @param <T> 数据类型
     * @return 未授权错误结果
     */
    public static <T> Result<T> unauthorized(String message) {
        Result<T> result = new Result<>();
        result.setCode(UNAUTHORIZED_CODE);
        result.setMessage(message);
        return result;
    }

    /**
     * 创建禁止访问错误结果
     *
     * @param message 错误消息
     * @param <T> 数据类型
     * @return 禁止访问错误结果
     */
    public static <T> Result<T> forbidden(String message) {
        Result<T> result = new Result<>();
        result.setCode(FORBIDDEN_CODE);
        result.setMessage(message);
        return result;
    }

    /**
     * 创建服务器错误结果
     *
     * @param message 错误消息
     * @param <T> 数据类型
     * @return 服务器错误结果
     */
    public static <T> Result<T> serverError(String message) {
        Result<T> result = new Result<>();
        result.setCode(SERVER_ERROR_CODE);
        result.setMessage(message);
        return result;
    }

    /**
     * 判断是否成功
     *
     * @return 是否成功
     */
    public boolean isSuccess() {
        return this.code == SUCCESS_CODE;
    }
}
