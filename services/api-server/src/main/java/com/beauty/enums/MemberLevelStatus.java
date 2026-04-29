package com.beauty.enums;

/**
 * 会员等级状态枚举
 * 用于定义会员等级的启用/禁用状态
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
public enum MemberLevelStatus {

    /**
     * 禁用状态 - 会员等级不可用
     */
    DISABLED(0, "禁用"),

    /**
     * 启用状态 - 会员等级可用
     */
    ENABLED(1, "启用");

    private final Integer code;
    private final String description;

    MemberLevelStatus(Integer code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * 根据code获取枚举值
     *
     * @param code 状态码
     * @return 枚举值，不存在返回null
     */
    public static MemberLevelStatus getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (MemberLevelStatus status : values()) {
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
