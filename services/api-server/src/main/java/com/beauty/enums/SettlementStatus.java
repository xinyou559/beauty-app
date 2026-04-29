package com.beauty.enums;

/**
 * 结算状态枚举
 * 定义商户结算单的状态
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
public enum SettlementStatus {

    /**
     * 待结算 - 结算单已生成，等待结算
     */
    PENDING(1, "待结算"),

    /**
     * 已结算 - 结算单已结算完成
     */
    SETTLED(2, "已结算"),

    /**
     * 已取消 - 结算单已取消
     */
    CANCELLED(3, "已取消");

    private final Integer code;
    private final String description;

    SettlementStatus(Integer code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * 根据code获取枚举值
     *
     * @param code 状态码
     * @return 枚举值，不存在返回null
     */
    public static SettlementStatus getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (SettlementStatus status : values()) {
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
