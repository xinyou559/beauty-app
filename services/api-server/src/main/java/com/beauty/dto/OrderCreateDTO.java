package com.beauty.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 订单创建请求DTO
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class OrderCreateDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    @NotNull(message = "用户ID不能为空")
    private Long userId;

    /**
     * 服务项目ID
     */
    @NotNull(message = "服务项目ID不能为空")
    private Long productId;

    /**
     * 技师ID
     */
    @NotNull(message = "技师ID不能为空")
    private Long technicianId;

    /**
     * 预约日期（格式：yyyy-MM-dd）
     */
    @NotBlank(message = "预约日期不能为空")
    private String appointmentDate;

    /**
     * 预约开始时间（格式：HH:mm）
     */
    @NotBlank(message = "预约开始时间不能为空")
    private String startTime;

    /**
     * 预约结束时间（格式：HH:mm）
     */
    @NotBlank(message = "预约结束时间不能为空")
    private String endTime;

    /**
     * 用户备注
     */
    private String userRemark;

    /**
     * 是否使用余额支付
     */
    private Boolean useBalance = false;

    /**
     * 是否使用微信支付
     */
    private Boolean useWechatPay = true;
}
