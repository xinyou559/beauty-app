package com.beauty.enums;

/**
 * 成长值类型枚举
 * 用于区分成长值增减的不同来源
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
public enum GrowthType {

    /**
     * 充值增加 - 用户充值会员时增加成长值
     */
    RECHARGE(1, "充值增加"),

    /**
     * 消费增加 - 用户消费时增加成长值
     */
    CONSUME(2, "消费增加"),

    /**
     * 退款扣减 - 用户退款时扣减成长值
     */
    REFUND(3, "退款扣减"),

    /**
     * 等级调整 - 管理员手动调整成长值
     */
    ADJUST(4, "等级调整");

    private final Integer code;
    private final String description;

    GrowthType(Integer code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * 根据code获取枚举值
     *
     * @param code 类型码
     * @return 枚举值，不存在返回null
     */
    public static GrowthType getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (GrowthType type : values()) {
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
