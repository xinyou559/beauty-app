package com.beauty.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.beauty.enums.RefundStatus;
import com.beauty.enums.RefundType;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 退款记录实体类
 * 记录用户的退款申请和退款流程
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
@TableName("refund")
public class Refund implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 退款记录唯一标识ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 关联的订单ID
     */
    private Long orderId;

    /**
     * 关联的订单编号
     */
    private String orderNo;

    /**
     * 关联的用户ID
     */
    private Long userId;

    /**
     * 退款类型
     * @see RefundType
     */
    private Integer type;

    /**
     * 申请退款金额（单位：分）
     */
    private Long applyAmount;

    /**
     * 实际退款金额（单位：分）
     */
    private Long refundAmount;

    /**
     * 退款状态
     * @see RefundStatus
     */
    private Integer status;

    /**
     * 退款原因
     */
    private String reason;

    /**
     * 用户申请的退款说明
     */
    private String userRemark;

    /**
     * 管理员处理的备注
     */
    private String adminRemark;

    /**
     * 审核人ID
     */
    private Long reviewerId;

    /**
     * 审核时间
     */
    private LocalDateTime reviewTime;

    /**
     * 退款时间
     */
    private LocalDateTime refundTime;

    /**
     * 退款流水号（微信支付退款单号）
     */
    private String refundNo;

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
     * 获取退款状态枚举
     *
     * @return 退款状态枚举
     */
    public RefundStatus getStatusEnum() {
        return RefundStatus.getByCode(this.status);
    }

    /**
     * 设置退款状态枚举
     *
     * @param status 状态枚举
     */
    public void setStatusEnum(RefundStatus status) {
        this.status = status != null ? status.getCode() : null;
    }

    /**
     * 获取退款类型枚举
     *
     * @return 退款类型枚举
     */
    public RefundType getTypeEnum() {
        return RefundType.getByCode(this.type);
    }

    /**
     * 设置退款类型枚举
     *
     * @param type 类型枚举
     */
    public void setTypeEnum(RefundType type) {
        this.type = type != null ? type.getCode() : null;
    }
}
