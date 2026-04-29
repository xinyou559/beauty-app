package com.beauty.dto;

import com.beauty.entity.Refund;
import com.beauty.enums.RefundStatus;
import com.beauty.enums.RefundType;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 退款记录视图对象
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class RefundVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 退款记录ID
     */
    private Long id;

    /**
     * 订单ID
     */
    private Long orderId;

    /**
     * 订单编号
     */
    private String orderNo;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 退款类型
     */
    private Integer type;

    /**
     * 退款类型描述
     */
    private String typeDesc;

    /**
     * 申请退款金额（元）
     */
    private BigDecimal applyAmount;

    /**
     * 实际退款金额（元）
     */
    private BigDecimal refundAmount;

    /**
     * 退款状态
     */
    private Integer status;

    /**
     * 退款状态描述
     */
    private String statusDesc;

    /**
     * 退款原因
     */
    private String reason;

    /**
     * 用户备注
     */
    private String userRemark;

    /**
     * 管理员备注
     */
    private String adminRemark;

    /**
     * 审核时间
     */
    private LocalDateTime reviewTime;

    /**
     * 退款时间
     */
    private LocalDateTime refundTime;

    /**
     * 退款流水号
     */
    private String refundNo;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 从实体转换到视图对象
     *
     * @param refund 退款实体
     * @return 退款视图对象
     */
    public static RefundVO fromEntity(Refund refund) {
        if (refund == null) {
            return null;
        }
        RefundVO vo = new RefundVO();
        vo.setId(refund.getId());
        vo.setOrderId(refund.getOrderId());
        vo.setOrderNo(refund.getOrderNo());
        vo.setUserId(refund.getUserId());
        vo.setType(refund.getType());
        vo.setTypeDesc(refund.getTypeEnum() != null ? refund.getTypeEnum().getDescription() : null);
        vo.setApplyAmount(refund.getApplyAmount() != null ?
            new BigDecimal(refund.getApplyAmount()).divide(new BigDecimal(100)) : null);
        vo.setRefundAmount(refund.getRefundAmount() != null ?
            new BigDecimal(refund.getRefundAmount()).divide(new BigDecimal(100)) : null);
        vo.setStatus(refund.getStatus());
        vo.setStatusDesc(refund.getStatusEnum() != null ? refund.getStatusEnum().getDescription() : null);
        vo.setReason(refund.getReason());
        vo.setUserRemark(refund.getUserRemark());
        vo.setAdminRemark(refund.getAdminRemark());
        vo.setReviewTime(refund.getReviewTime());
        vo.setRefundTime(refund.getRefundTime());
        vo.setRefundNo(refund.getRefundNo());
        vo.setCreateTime(refund.getCreateTime());
        return vo;
    }
}
