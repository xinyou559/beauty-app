package com.beauty.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 商户结算明细实体类
 * 记录结算单中每个订单的结算明细
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
@TableName("merchant_settlement")
public class MerchantSettlement implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 明细唯一标识ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 关联的结算单ID
     */
    private Long settlementId;

    /**
     * 关联的结算单编号
     */
    private String settlementNo;

    /**
     * 关联的订单ID
     */
    private Long orderId;

    /**
     * 关联的订单编号
     */
    private String orderNo;

    /**
     * 关联的商户ID
     */
    private Long merchantId;

    /**
     * 订单完成时间
     */
    private LocalDateTime orderCompleteTime;

    /**
     * 订单金额（单位：分）
     */
    private Long orderAmount;

    /**
     * 平台抽佣比例（百分比，如20表示20%）
     */
    private Integer platformRate;

    /**
     * 平台抽佣金额（单位：分）
     */
    private Long platformCommission;

    /**
     * 分销佣金预留（单位：分）
     */
    private Long distributionReserve;

    /**
     * 商户实结金额（单位：分）
     */
    private Long merchantAmount;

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
}
