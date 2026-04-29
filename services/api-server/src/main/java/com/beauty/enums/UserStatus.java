package com.beauty.enums;

/**
 * 用户状态枚举
 * 用于定义C端用户账号的状态
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
public enum UserStatus {

    /**
     * 正常状态 - 用户可以正常登录和使用所有功能
     */
    NORMAL(0, "正常"),

    /**
     * 禁用状态 - 用户被禁用，无法登录和使用功能
     */
    DISABLED(1, "禁用"),

    /**
     * 注销状态 - 用户主动注销账号
     */
    CANCELLED(2, "已注销");

    private final Integer code;
    private final String description;

    UserStatus(Integer code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * 根据code获取枚举值
     *
     * @param code 状态码
     * @return 枚举值，不存在返回null
     */
    public static UserStatus getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (UserStatus status : values()) {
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
