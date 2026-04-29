package com.beauty.enums;

/**
 * 支付方式枚举
 * 定义支持的支付渠道
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
public enum PayMethod {

    /**
     * 微信支付
     */
    WECHAT(1, "微信支付"),

    /**
     * 会员余额支付
     */
    BALANCE(2, "余额支付"),

    /**
     * 组合支付（微信+余额）
     */
    COMBINED(3, "组合支付");

    private final Integer code;
    private final String description;

    PayMethod(Integer code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * 根据code获取枚举值
     *
     * @param code 状态码
     * @return 枚举值，不存在返回null
     */
    public static PayMethod getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (PayMethod method : values()) {
            if (method.code.equals(code)) {
                return method;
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
