package com.beauty.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 佣金汇总信息DTO
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class CommissionSummaryDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 累计佣金（元）
     */
    private BigDecimal totalCommission;

    /**
     * 已释放佣金（元）
     */
    private BigDecimal releasedCommission;

    /**
     * 待释放佣金（元）
     */
    private BigDecimal pendingCommission;

    /**
     * 已提现佣金（元）
     */
    private BigDecimal withdrawnCommission;

    /**
     * 可提现佣金（元）
     */
    private BigDecimal withdrawableCommission;
}
