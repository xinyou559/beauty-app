package com.beauty.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 商户响应DTO
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class MerchantResponse {

    /**
     * 商户ID
     */
    private String merchantId;

    /**
     * 商户名称
     */
    private String name;

    /**
     * 联系人
     */
    private String contact;

    /**
     * 联系电话
     */
    private String phone;

    /**
     * 商户地址
     */
    private String address;

    /**
     * 商户描述
     */
    private String description;

    /**
     * 商户状态
     */
    private String status;

    /**
     * 技师数量
     */
    private Integer technicianCount;

    /**
     * 创建时间
     */
    private LocalDateTime createdAt;
}
