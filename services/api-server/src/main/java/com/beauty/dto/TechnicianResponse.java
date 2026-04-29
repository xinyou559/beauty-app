package com.beauty.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 技师响应DTO
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class TechnicianResponse {

    /**
     * 技师ID
     */
    private String technicianId;

    /**
     * 技师姓名
     */
    private String name;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 所属商户ID
     */
    private String merchantId;

    /**
     * 头像URL
     */
    private String avatar;

    /**
     * 职称/头衔
     */
    private String title;

    /**
     * 个人简介
     */
    private String introduction;

    /**
     * 技师状态
     */
    private String status;

    /**
     * 创建时间
     */
    private LocalDateTime createdAt;
}
