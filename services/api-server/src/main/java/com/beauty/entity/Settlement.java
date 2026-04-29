package com.beauty.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.beauty.enums.SettlementStatus;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 商户结算实体类
 * 记录商户的结算单，包含结算周期内的订单汇总
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
@TableName("settlement")
public class Settlement implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 结算单唯一标识ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 结算单编号
     */
    private String settlementNo;

    /**
     * 关联的商户ID
     */
    private Long merchantId;

    /**
     * 商户名称
     */
    private String merchantName;

    /**
     * 结算周期开始日期
     */
    private LocalDateTime periodStartDate;

    /**
     * 结算周期结束日期
     */
    private LocalDateTime periodEndDate;

    /**
     * 结算订单数量
     */
    private Integer orderCount;

    /**
     * 订单总金额（单位：分）
     */
    private Long totalAmount;

    /**
     * 平台抽佣金额（单位：分）
     */
    private Long platformCommission;

    /**
     * 分销佣金预留（单位：分）
     */
    private Long distributionReserve;

    /**
     * 商户应结金额（单位：分）
     */
    private Long settleAmount;

    /**
     * 结算状态
     * @see SettlementStatus
     */
    private Integer status;

    /**
     * 结算日期
     */
    private LocalDateTime settleDate;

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
     * 获取结算状态枚举
     *
     * @return 结算状态枚举
     */
    public SettlementStatus getStatusEnum() {
        return SettlementStatus.getByCode(this.status);
    }

    /**
     * 设置结算状态枚举
     *
     * @param status 状态枚举
     */
    public void setStatusEnum(SettlementStatus status) {
        this.status = status != null ? status.getCode() : null;
    }
}
