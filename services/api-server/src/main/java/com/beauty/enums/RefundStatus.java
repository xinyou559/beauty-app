package com.beauty.enums;

/**
 * 退款状态枚举
 * 定义退款申请的处理状态
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
public enum RefundStatus {

    /**
     * 待处理 - 退款申请已提交，等待审核
     */
    PENDING(1, "待处理"),

    /**
     * 审核通过 - 退款申请已通过，准备退款
     */
    APPROVED(2, "审核通过"),

    /**
     * 审核拒绝 - 退款申请被拒绝
     */
    REJECTED(3, "审核拒绝"),

    /**
     * 退款中 - 正在退款中
     */
    REFUNDING(4, "退款中"),

    /**
     * 已完成 - 退款已完成
     */
    COMPLETED(5, "已完成"),

    /**
     * 已取消 - 退款申请已取消
     */
    CANCELLED(6, "已取消");

    private final Integer code;
    private final String description;

    RefundStatus(Integer code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * 根据code获取枚举值
     *
     * @param code 状态码
     * @return 枚举值，不存在返回null
     */
    public static RefundStatus getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (RefundStatus status : values()) {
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
