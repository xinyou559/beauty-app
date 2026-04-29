package com.beauty.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 提现申请请求DTO
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class WithdrawalApplyDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    @NotNull(message = "用户ID不能为空")
    private Long userId;

    /**
     * 提现金额（分）
     */
    @NotNull(message = "提现金额不能为空")
    private Long amount;

    /**
     * 用户备注
     */
    private String userRemark;
}
