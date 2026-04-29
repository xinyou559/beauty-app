package com.beauty.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 充值请求DTO
 * 用于会员充值
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class RechargeDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 充值金额（单位：元）
     */
    @NotNull(message = "充值金额不能为空")
    private BigDecimal amount;

    /**
     * 支付方式（如微信支付）
     */
    private String payMethod;

    /**
     * 充值档位ID（可选，用于选择预设档位）
     */
    private Long packageId;
}
