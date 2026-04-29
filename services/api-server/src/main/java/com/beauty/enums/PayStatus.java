package com.beauty.enums;

/**
 * 支付状态枚举
 * 定义支付的基本状态
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
public enum PayStatus {

    /**
     * 未支付
     */
    UNPAID(0, "未支付"),

    /**
     * 已支付
     */
    PAID(1, "已支付"),

    /**
     * 已退款
     */
    REFUNDED(2, "已退款"),

    /**
     * 退款中
     */
    REFUNDING(3, "退款中");

    private final Integer code;
    private final String description;

    PayStatus(Integer code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * 根据code获取枚举值
     *
     * @param code 状态码
     * @return 枚举值，不存在返回null
     */
    public static PayStatus getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (PayStatus status : values()) {
            if (status.code.equals(code)) {
                return status;
            }
        }
        return null;
    }

    public Integer getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }
}
