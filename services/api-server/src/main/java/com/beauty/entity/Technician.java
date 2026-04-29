package com.beauty.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 技师实体类
 *
 * @author 后端开发团队
 * @version 1.0.0
 * <p>
 * 表名：t_technician
 * 说明：存储技师基本信息
 * </p>
 */
@Data
@TableName("t_technician")
public class Technician implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 技师ID
     */
    @TableId(value = "technician_id", type = IdType.ASSIGN_ID)
    private String technicianId;

    /**
     * 技师姓名
     */
    @TableField("name")
    private String name;

    /**
     * 手机号
     */
    @TableField("phone")
    private String phone;

    /**
     * 所属商户ID
     */
    @TableField("merchant_id")
    private String merchantId;

    /**
     * 头像URL
     */
    @TableField("avatar")
    private String avatar;

    /**
     * 职称/头衔
     */
    @TableField("title")
    private String title;

    /**
     * 个人简介
     */
    @TableField("introduction")
    private String introduction;

    /**
     * 技师状态：ENABLED-启用，DISABLED-禁用
     */
    @TableField("status")
    private String status;

    /**
     * 创建时间
     */
    @TableField(value = "created_at", fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    /**
     * 更新时间
     */
    @TableField(value = "updated_at", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;

    /**
     * 逻辑删除标记：0-未删除，1-已删除
     */
    @TableLogic
    @TableField("deleted")
    private Integer deleted;
}
