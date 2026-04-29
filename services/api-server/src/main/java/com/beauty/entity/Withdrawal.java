package com.beauty.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.beauty.enums.WithdrawalStatus;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 提现记录实体类
 * 记录用户的佣金提现申请
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
@TableName("withdrawal")
public class Withdrawal implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 提现记录唯一标识ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 提现单号
     */
    private String withdrawalNo;

    /**
     * 用户ID（推荐人）
     */
    private Long userId;

    /**
     * 提现金额（单位：分）
     */
    private Long amount;

    /**
     * 实际到账金额（单位：分）
     */
    private Long actualAmount;

    /**
     * 手续费（单位：分）
     */
    private Long fee;

    /**
     * 微信用户openid（用于打款）
     */
    private String openId;

    /**
     * 提现状态
     * @see WithdrawalStatus
     */
    private Integer status;

    /**
     * 审核人ID
     */
    private Long reviewerId;

    /**
     * 审核时间
     */
    private LocalDateTime reviewTime;

    /**
     * 审核备注
     */
    private String reviewRemark;

    /**
     * 打款时间
     */
    private LocalDateTime payTime;

    /**
     * 微信支付流水号
     */
    private String payNo;

    /**
     * 用户申请备注
     */
    private String userRemark;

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
     * 获取提现状态枚举
     *
     * @return 提现状态枚举
     */
    public WithdrawalStatus getStatusEnum() {
        return WithdrawalStatus.getByCode(this.status);
    }

    /**
     * 设置提现状态枚举
     *
     * @param status 状态枚举
     */
    public void setStatusEnum(WithdrawalStatus status) {
        this.status = status != null ? status.getCode() : null;
    }
}
