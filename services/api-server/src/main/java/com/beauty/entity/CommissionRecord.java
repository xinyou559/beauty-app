package com.beauty.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.beauty.enums.CommissionStatus;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 佣金记录实体类
 * 记录推荐人获得的每一笔佣金
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
@TableName("commission_record")
public class CommissionRecord implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 佣金记录唯一标识ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 推荐人用户ID（A）
     */
    private Long referrerId;

    /**
     * 被推荐人用户ID（B）
     */
    private Long referredId;

    /**
     * 关联的订单ID
     */
    private Long orderId;

    /**
     * 关联的订单编号
     */
    private String orderNo;

    /**
     * 关联的分销关系ID
     */
    private Long relationId;

    /**
     * 佣金金额（单位：分）
     */
    private Long amount;

    /**
     * 佣金状态
     * @see CommissionStatus
     */
    private Integer status;

    /**
     * 释放时间（订单核销后）
     */
    private LocalDateTime releaseTime;

    /**
     * 提现记录ID（如果已提现）
     */
    private Long withdrawalId;

    /**
     * 备注
     */
    private String remark;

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
     * 获取佣金状态枚举
     *
     * @return 佣金状态枚举
     */
    public CommissionStatus getStatusEnum() {
        return CommissionStatus.getByCode(this.status);
    }

    /**
     * 设置佣金状态枚举
     *
     * @param status 状态枚举
     */
    public void setStatusEnum(CommissionStatus status) {
        this.status = status != null ? status.getCode() : null;
    }
}
