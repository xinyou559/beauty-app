package com.beauty.dto;

import com.beauty.entity.Withdrawal;
import com.beauty.enums.WithdrawalStatus;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 提现记录视图对象
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class WithdrawalVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 提现记录ID
     */
    private Long id;

    /**
     * 提现单号
     */
    private String withdrawalNo;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 用户昵称
     */
    private String userNickname;

    /**
     * 提现金额（元）
     */
    private BigDecimal amount;

    /**
     * 实际到账金额（元）
     */
    private BigDecimal actualAmount;

    /**
     * 手续费（元）
     */
    private BigDecimal fee;

    /**
     * 提现状态
     */
    private Integer status;

    /**
     * 提现状态描述
     */
    private String statusDesc;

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
    private LocalDateTime createTime;

    /**
     * 从实体转换到视图对象
     *
     * @param withdrawal 提现记录实体
     * @return 提现记录视图对象
     */
    public static WithdrawalVO fromEntity(Withdrawal withdrawal) {
        if (withdrawal == null) {
            return null;
        }
        WithdrawalVO vo = new WithdrawalVO();
        vo.setId(withdrawal.getId());
        vo.setWithdrawalNo(withdrawal.getWithdrawalNo());
        vo.setUserId(withdrawal.getUserId());
        vo.setAmount(withdrawal.getAmount() != null ?
            new BigDecimal(withdrawal.getAmount()).divide(new BigDecimal(100)) : null);
        vo.setActualAmount(withdrawal.getActualAmount() != null ?
            new BigDecimal(withdrawal.getActualAmount()).divide(new BigDecimal(100)) : null);
        vo.setFee(withdrawal.getFee() != null ?
            new BigDecimal(withdrawal.getFee()).divide(new BigDecimal(100)) : null);
        vo.setStatus(withdrawal.getStatus());
        vo.setStatusDesc(withdrawal.getStatusEnum() != null ? withdrawal.getStatusEnum().getDescription() : null);
        vo.setReviewerId(withdrawal.getReviewerId());
        vo.setReviewTime(withdrawal.getReviewTime());
        vo.setReviewRemark(withdrawal.getReviewRemark());
        vo.setPayTime(withdrawal.getPayTime());
        vo.setPayNo(withdrawal.getPayNo());
        vo.setUserRemark(withdrawal.getUserRemark());
        vo.setCreateTime(withdrawal.getCreateTime());
        return vo;
    }
}
