package com.beauty.dto;

import com.beauty.entity.CommissionRecord;
import com.beauty.enums.CommissionStatus;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 佣金记录视图对象
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class CommissionRecordVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 佣金记录ID
     */
    private Long id;

    /**
     * 推荐人用户ID
     */
    private Long referrerId;

    /**
     * 推荐人昵称
     */
    private String referrerNickname;

    /**
     * 被推荐人用户ID
     */
    private Long referredId;

    /**
     * 被推荐人昵称
     */
    private String referredNickname;

    /**
     * 订单ID
     */
    private Long orderId;

    /**
     * 订单编号
     */
    private String orderNo;

    /**
     * 佣金金额（元）
     */
    private BigDecimal amount;

    /**
     * 佣金状态
     */
    private Integer status;

    /**
     * 佣金状态描述
     */
    private String statusDesc;

    /**
     * 释放时间
     */
    private LocalDateTime releaseTime;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 从实体转换到视图对象
     *
     * @param record 佣金记录实体
     * @return 佣金记录视图对象
     */
    public static CommissionRecordVO fromEntity(CommissionRecord record) {
        if (record == null) {
            return null;
        }
        CommissionRecordVO vo = new CommissionRecordVO();
        vo.setId(record.getId());
        vo.setReferrerId(record.getReferrerId());
        vo.setReferredId(record.getReferredId());
        vo.setOrderId(record.getOrderId());
        vo.setOrderNo(record.getOrderNo());
        vo.setAmount(record.getAmount() != null ?
            new BigDecimal(record.getAmount()).divide(new BigDecimal(100)) : null);
        vo.setStatus(record.getStatus());
        vo.setStatusDesc(record.getStatusEnum() != null ? record.getStatusEnum().getDescription() : null);
        vo.setReleaseTime(record.getReleaseTime());
        vo.setRemark(record.getRemark());
        vo.setCreateTime(record.getCreateTime());
        return vo;
    }
}
