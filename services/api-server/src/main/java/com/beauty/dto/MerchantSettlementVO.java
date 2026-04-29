package com.beauty.dto;

import com.beauty.entity.MerchantSettlement;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 商户结算明细视图对象
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class MerchantSettlementVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 明细ID
     */
    private Long id;

    /**
     * 结算单ID
     */
    private Long settlementId;

    /**
     * 结算单编号
     */
    private String settlementNo;

    /**
     * 订单ID
     */
    private Long orderId;

    /**
     * 订单编号
     */
    private String orderNo;

    /**
     * 商户ID
     */
    private Long merchantId;

    /**
     * 订单完成时间
     */
    private LocalDateTime orderCompleteTime;

    /**
     * 订单金额（元）
     */
    private BigDecimal orderAmount;

    /**
     * 平台抽佣比例
     */
    private Integer platformRate;

    /**
     * 平台抽佣金额（元）
     */
    private BigDecimal platformCommission;

    /**
     * 分销佣金预留（元）
     */
    private BigDecimal distributionReserve;

    /**
     * 商户实结金额（元）
     */
    private BigDecimal merchantAmount;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 从实体转换到视图对象
     *
     * @param settlement 明细实体
     * @return 商户结算明细视图对象
     */
    public static MerchantSettlementVO fromEntity(MerchantSettlement settlement) {
        if (settlement == null) {
            return null;
        }
        MerchantSettlementVO vo = new MerchantSettlementVO();
        vo.setId(settlement.getId());
        vo.setSettlementId(settlement.getSettlementId());
        vo.setSettlementNo(settlement.getSettlementNo());
        vo.setOrderId(settlement.getOrderId());
        vo.setOrderNo(settlement.getOrderNo());
        vo.setMerchantId(settlement.getMerchantId());
        vo.setOrderCompleteTime(settlement.getOrderCompleteTime());
        vo.setOrderAmount(settlement.getOrderAmount() != null ?
            new BigDecimal(settlement.getOrderAmount()).divide(new BigDecimal(100)) : null);
        vo.setPlatformRate(settlement.getPlatformRate());
        vo.setPlatformCommission(settlement.getPlatformCommission() != null ?
            new BigDecimal(settlement.getPlatformCommission()).divide(new BigDecimal(100)) : null);
        vo.setDistributionReserve(settlement.getDistributionReserve() != null ?
            new BigDecimal(settlement.getDistributionReserve()).divide(new BigDecimal(100)) : null);
        vo.setMerchantAmount(settlement.getMerchantAmount() != null ?
            new BigDecimal(settlement.getMerchantAmount()).divide(new BigDecimal(100)) : null);
        vo.setCreateTime(settlement.getCreateTime());
        return vo;
    }
}
