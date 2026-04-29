package com.beauty.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 商户实体类
 *
 * @author 后端开发团队
 * @version 1.0.0
 * <p>
 * 表名：t_merchant
 * 说明：存储商户基本信息
 * </p>
 */
@Data
@TableName("t_merchant")
public class Merchant implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 商户ID
     */
    @TableId(value = "merchant_id", type = IdType.ASSIGN_ID)
    private String merchantId;

    /**
     * 商户名称
     */
    @TableField("name")
    private String name;

    /**
     * 联系人
     */
    @TableField("contact")
    private String contact;

    /**
     * 联系电话
     */
    @TableField("phone")
    private String phone;

    /**
     * 商户地址
     */
    @TableField("address")
    private String address;

    /**
     * 商户描述
     */
    @TableField("description")
    private String description;

    /**
     * 商户状态：ENABLED-启用，DISABLED-禁用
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
