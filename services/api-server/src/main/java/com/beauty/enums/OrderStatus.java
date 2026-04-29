package com.beauty.enums;

/**
 * 订单状态枚举
 * 定义订单的完整生命周期状态
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
public enum OrderStatus {

    /**
     * 待支付 - 订单创建成功，等待用户支付
     */
    PENDING_PAYMENT(1, "待支付"),

    /**
     * 已支付 - 用户已支付，等待平台分配给商户
     */
    PAID(2, "已支付"),

    /**
     * 已分配 - 订单已分配给商户，等待商户确认
     */
    ASSIGNED(3, "已分配"),

    /**
     * 已确认 - 技师已确认接单
     */
    CONFIRMED(4, "已确认"),

    /**
     * 已完成 - 订单已核销，服务完成
     */
    COMPLETED(5, "已完成"),

    /**
     * 已退款 - 订单已退款
     */
    REFUNDED(6, "已退款"),

    /**
     * 已取消 - 订单已取消
     */
    CANCELLED(7, "已取消");

    private final Integer code;
    private final String description;

    OrderStatus(Integer code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * 根据code获取枚举值
     *
     * @param code 状态码
     * @return 枚举值，不存在返回null
     */
    public static OrderStatus getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (OrderStatus status : values()) {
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
