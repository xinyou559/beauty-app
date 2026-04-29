package com.beauty.dto;

import com.beauty.entity.Settlement;
import com.beauty.enums.SettlementStatus;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 结算单视图对象
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class SettlementVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 结算单ID
     */
    private Long id;

    /**
     * 结算单编号
     */
    private String settlementNo;

    /**
     * 商户ID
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
     * 订单总金额（元）
     */
    private BigDecimal totalAmount;

    /**
     * 平台抽佣金额（元）
     */
    private BigDecimal platformCommission;

    /**
     * 分销佣金预留（元）
     */
    private BigDecimal distributionReserve;

    /**
     * 商户应结金额（元）
     */
    private BigDecimal settleAmount;

    /**
     * 结算状态
     */
    private Integer status;

    /**
     * 结算状态描述
     */
    private String statusDesc;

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
    private LocalDateTime createTime;

    /**
     * 结算明细列表
     */
    private List<MerchantSettlementVO> items;

    /**
     * 从实体转换到视图对象
     *
     * @param settlement 结算实体
     * @return 结算单视图对象
     */
    public static SettlementVO fromEntity(Settlement settlement) {
        if (settlement == null) {
            return null;
        }
        SettlementVO vo = new SettlementVO();
        vo.setId(settlement.getId());
        vo.setSettlementNo(settlement.getSettlementNo());
        vo.setMerchantId(settlement.getMerchantId());
        vo.setMerchantName(settlement.getMerchantName());
        vo.setPeriodStartDate(settlement.getPeriodStartDate());
        vo.setPeriodEndDate(settlement.getPeriodEndDate());
        vo.setOrderCount(settlement.getOrderCount());
        vo.setTotalAmount(settlement.getTotalAmount() != null ?
            new BigDecimal(settlement.getTotalAmount()).divide(new BigDecimal(100)) : null);
        vo.setPlatformCommission(settlement.getPlatformCommission() != null ?
            new BigDecimal(settlement.getPlatformCommission()).divide(new BigDecimal(100)) : null);
        vo.setDistributionReserve(settlement.getDistributionReserve() != null ?
            new BigDecimal(settlement.getDistributionReserve()).divide(new BigDecimal(100)) : null);
        vo.setSettleAmount(settlement.getSettleAmount() != null ?
            new BigDecimal(settlement.getSettleAmount()).divide(new BigDecimal(100)) : null);
        vo.setStatus(settlement.getStatus());
        vo.setStatusDesc(settlement.getStatusEnum() != null ? settlement.getStatusEnum().getDescription() : null);
        vo.setSettleDate(settlement.getSettleDate());
        vo.setRemark(settlement.getRemark());
        vo.setCreateTime(settlement.getCreateTime());
        return vo;
    }
}
