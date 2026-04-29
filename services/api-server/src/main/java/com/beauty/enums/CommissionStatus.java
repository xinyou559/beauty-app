package com.beauty.enums;

/**
 * 佣金状态枚举
 * 定义佣金的生命周期状态
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
public enum CommissionStatus {

    /**
     * 待释放 - 订单已支付但未核销，佣金暂时冻结
     */
    PENDING(1, "待释放"),

    /**
     * 已释放 - 订单核销后，佣金释放给推荐人
     */
    RELEASED(2, "已释放"),

    /**
     * 已提现 - 佣金已提现
     */
    WITHDRAWN(3, "已提现"),

    /**
     * 已失效 - 订单退款，佣金失效
     */
    INVALID(4, "已失效");

    private final Integer code;
    private final String description;

    CommissionStatus(Integer code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * 根据code获取枚举值
     *
     * @param code 状态码
     * @return 枚举值，不存在返回null
     */
    public static CommissionStatus getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (CommissionStatus status : values()) {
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
