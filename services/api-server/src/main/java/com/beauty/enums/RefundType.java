package com.beauty.enums;

/**
 * 退款类型枚举
 * 定义退款的原因类型
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
public enum RefundType {

    /**
     * 用户主动退款 - 用户因故无法到店，主动申请退款
     */
    USER_REQUEST(1, "用户主动退款"),

    /**
     * 订单取消退款 - 订单超时未分配或未支付被系统取消
     */
    ORDER_CANCEL(2, "订单取消退款"),

    /**
     * 平台强制退款 - 平台运营方强制退款（如用户投诉）
     */
    PLATFORM_FORCE(3, "平台强制退款"),

    /**
     * 系统错误退款 - 由于系统错误导致的退款
     */
    SYSTEM_ERROR(4, "系统错误退款");

    private final Integer code;
    private final String description;

    RefundType(Integer code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * 根据code获取枚举值
     *
     * @param code 类型码
     * @return 枚举值，不存在返回null
     */
    public static RefundType getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (RefundType type : values()) {
            if (type.code.equals(code)) {
                return type;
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
