package com.beauty.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.beauty.enums.BalanceType;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 余额变动日志实体类
 * 记录用户余额的每一笔变动，用于审计和明细查询
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
@TableName("balance_log")
public class BalanceLog implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 日志唯一标识ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 关联的用户ID
     */
    private Long userId;

    /**
     * 关联的会员ID
     */
    private Long memberId;

    /**
     * 变动类型：1-充值增加，2-消费扣减，3-退款增加，4-提现扣减，5-调整增加，6-调整扣减
     * @see BalanceType
     */
    private Integer type;

    /**
     * 变动金额（单位：分），正数表示增加，负数表示扣减
     */
    private Long amount;

    /**
     * 变动前余额（单位：分）
     */
    private Long balanceBefore;

    /**
     * 变动后余额（单位：分）
     */
    private Long balanceAfter;

    /**
     * 关联的业务单号（如订单号、充值单号等）
     */
    private String businessNo;

    /**
     * 变动描述/备注
     */
    private String description;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 逻辑删除标记：0-未删除，1-已删除
     */
    @TableLogic
    private Integer deleted;

    /**
     * 获取变动类型枚举
     *
     * @return 变动类型枚举
     */
    public BalanceType getTypeEnum() {
        return BalanceType.getByCode(this.type);
    }

    /**
     * 设置变动类型枚举
     *
     * @param type 变动类型枚举
     */
    public void setTypeEnum(BalanceType type) {
        this.type = type != null ? type.getCode() : null;
    }
}
