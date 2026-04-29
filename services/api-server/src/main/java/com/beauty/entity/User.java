package com.beauty.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.beauty.enums.UserStatus;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 用户实体类
 * 代表C端注册用户，包含基本的登录信息和会员信息
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
@TableName("user")
public class User implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户唯一标识ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 用户的微信OpenID，用于微信授权登录
     */
    private String openId;

    /**
     * 用户的微信UnionID，微信多平台打通使用
     */
    private String unionId;

    /**
     * 用户昵称
     */
    private String nickname;

    /**
     * 用户头像URL
     */
    private String avatarUrl;

    /**
     * 用户手机号码
     */
    private String phone;

    /**
     * 用户性别：0-未知，1-男，2-女
     */
    private Integer gender;

    /**
     * 用户状态：0-正常，1-禁用，2-已注销
     * @see UserStatus
     */
    private Integer status;

    /**
     * 推荐的推荐人用户ID，为空表示没有推荐人
     */
    private Long referrerId;

    /**
     * 用户注册来源：小程序、APP等
     */
    private String source;

    /**
     * 用户最后一次登录时间
     */
    private LocalDateTime lastLoginTime;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 逻辑删除标记：0-未删除，1-已删除
     */
    @TableLogic
    private Integer deleted;

    /**
     * 获取用户状态枚举
     *
     * @return 用户状态枚举
     */
    public UserStatus getStatusEnum() {
        return UserStatus.getByCode(this.status);
    }

    /**
     * 设置用户状态枚举
     *
     * @param status 状态枚举
     */
    public void setStatusEnum(UserStatus status) {
        this.status = status != null ? status.getCode() : null;
    }
}
