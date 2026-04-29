package com.beauty.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 退款审核请求DTO
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class RefundAuditDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 退款记录ID
     */
    @NotNull(message = "退款ID不能为空")
    private Long refundId;

    /**
     * 审核人ID
     */
    @NotNull(message = "审核人ID不能为空")
    private Long reviewerId;

    /**
     * 审核结果：true-通过，false-拒绝
     */
    @NotNull(message = "审核结果不能为空")
    private Boolean approved;

    /**
     * 管理员备注
     */
    private String adminRemark;
}
