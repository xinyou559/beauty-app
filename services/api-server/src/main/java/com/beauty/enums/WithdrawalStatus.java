package com.beauty.enums;

/**
 * 提现状态枚举
 * 定义提现申请的处理状态
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
public enum WithdrawalStatus {

    /**
     * 待审核 - 提现申请已提交，等待审核
     */
    PENDING(1, "待审核"),

    /**
     * 审核通过 - 提现申请已通过，准备打款
     */
    APPROVED(2, "审核通过"),

    /**
     * 审核拒绝 - 提现申请被拒绝
     */
    REJECTED(3, "审核拒绝"),

    /**
     * 打款中 - 正在打款
     */
    PAYING(4, "打款中"),

    /**
     * 已完成 - 提现已完成
     */
    COMPLETED(5, "已完成"),

    /**
     * 已取消 - 提现申请已取消
     */
    CANCELLED(6, "已取消");

    private final Integer code;
    private final String description;

    WithdrawalStatus(Integer code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * 根据code获取枚举值
     *
     * @param code 状态码
     * @return 枚举值，不存在返回null
     */
    public static WithdrawalStatus getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (WithdrawalStatus status : values()) {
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
