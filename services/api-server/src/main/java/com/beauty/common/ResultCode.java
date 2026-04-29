package com.beauty.common;

/**
 * 统一响应码枚举类
 *
 * @author 后端开发团队
 * @version 1.0.0
 * <p>
 * 错误码规范：
 * - 0: 成功
 * - 4xxxx: 客户端错误
 * - 5xxxx: 服务端错误
 * </p>
 */
public enum ResultCode {

    // 成功
    SUCCESS(0, "操作成功"),

    // 客户端错误码 - 4xxxx
    // 参数错误 - 400xx
    PARAM_INVALID(40001, "参数无效"),
    PARAM_MISSING(40002, "缺少必需参数"),
    PARAM_TYPE_ERROR(40003, "参数类型错误"),

    // 业务错误 - 401xx
    MERCHANT_NOT_FOUND(40101, "商户不存在或已禁用"),
    MERCHANT_DISABLED(40102, "商户已禁用"),

    // 技师错误 - 402xx
    TECHNICIAN_NOT_FOUND(40201, "技师不存在或已禁用"),
    TECHNICIAN_DISABLED(40202, "技师已禁用"),
    TECHNICIAN_NOT_AVAILABLE(40203, "技师在该时段不可用"),

    // 服务项目错误 - 403xx
    SERVICE_NOT_FOUND(40301, "服务项目不存在或已下架"),
    SERVICE_DISABLED(40302, "服务项目已下架"),

    // 订单错误 - 404xx
    ORDER_NOT_FOUND(40401, "订单不存在"),
    ORDER_STATUS_ERROR(40402, "订单状态不允许该操作"),
    ORDER_EXPIRED(40403, "订单已过期"),
    REFUND_AMOUNT_EXCEED(40404, "退款金额超出可退金额"),

    // 会员错误 - 405xx
    MEMBER_NOT_FOUND(40501, "会员不存在"),
    MEMBER_BALANCE_INSUFFICIENT(40502, "会员余额不足"),
    WITHDRAWAL_AMOUNT_TOO_SMALL(40503, "提现金额小于最小金额"),

    // 分销错误 - 406xx
    DISTRIBUTION_BIND_FAILED(40601, "分销绑定失败"),
    DISTRIBUTION_RELATION_NOT_FOUND(40602, "分销关系不存在"),

    // 支付错误 - 407xx
    PAYMENT_FAILED(40701, "支付失败"),
    PAYMENT_SIGN_ERROR(40702, "支付签名错误"),
    PAYMENT_CALLBACK_ERROR(40703, "支付回调处理失败"),

    // 退款错误 - 408xx
    REFUND_NOT_FOUND(40801, "退款记录不存在"),
    REFUND_STATUS_ERROR(40802, "退款状态不允许该操作"),

    // 认证授权错误 - 409xx
    UNAUTHORIZED(40901, "未授权访问"),
    TOKEN_INVALID(40902, "Token无效"),
    TOKEN_EXPIRED(40903, "Token已过期"),

    // 权限错误 - 410xx
    PERMISSION_DENIED(41001, "无权限操作"),

    // 服务端错误码 - 5xxxx
    INTERNAL_ERROR(50001, "服务器内部错误"),
    DATABASE_ERROR(50002, "数据库操作失败"),
    SERVICE_UNAVAILABLE(50003, "服务暂不可用");

    /**
     * 错误码
     */
    private final int code;

    /**
     * 错误消息
     */
    private final String message;

    /**
     * 构造函数
     *
     * @param code    错误码
     * @param message 错误消息
     */
    ResultCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    /**
     * 获取错误码
     *
     * @return 错误码
     */
    public int getCode() {
        return code;
    }

    /**
     * 获取错误消息
     *
     * @return 错误消息
     */
    public String getMessage() {
        return message;
    }
}
