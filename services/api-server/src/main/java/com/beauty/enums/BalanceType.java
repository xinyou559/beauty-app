package com.beauty.enums;

/**
 * 余额变动类型枚举
 * 用于区分余额增减的不同来源
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
public enum BalanceType {

    /**
     * 充值增加 - 用户充值余额
     */
    RECHARGE(1, "充值增加"),

    /**
     * 消费扣减 - 用户下单消费时扣减余额
     */
    CONSUME(2, "消费扣减"),

    /**
     * 退款增加 - 用户退款时增加余额
     */
    REFUND(3, "退款增加"),

    /**
     * 提现扣减 - 用户提现时扣减余额
     */
    WITHDRAW(4, "提现扣减"),

    /**
     * 调整增加 - 管理员手动增加余额
     */
    ADJUST_ADD(5, "调整增加"),

    /**
     * 调整扣减 - 管理员手动扣减余额
     */
    ADJUST_SUB(6, "调整扣减");

    private final Integer code;
    private final String description;

    BalanceType(Integer code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * 根据code获取枚举值
     *
     * @param code 类型码
     * @return 枚举值，不存在返回null
     */
    public static BalanceType getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (BalanceType type : values()) {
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
