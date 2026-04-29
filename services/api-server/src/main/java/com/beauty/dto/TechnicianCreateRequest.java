package com.beauty.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 技师创建请求DTO
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class TechnicianCreateRequest {

    /**
     * 技师姓名
     */
    @NotBlank(message = "技师姓名不能为空")
    private String name;

    /**
     * 手机号
     */
    @NotBlank(message = "手机号不能为空")
    private String phone;

    /**
     * 所属商户ID
     */
    @NotBlank(message = "所属商户ID不能为空")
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
}
