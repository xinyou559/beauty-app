package com.beauty.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 商户创建请求DTO
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class MerchantCreateRequest {

    /**
     * 商户名称
     */
    @NotBlank(message = "商户名称不能为空")
    private String name;

    /**
     * 联系人
     */
    @NotBlank(message = "联系人不能为空")
    private String contact;

    /**
     * 联系电话
     */
    @NotBlank(message = "联系电话不能为空")
    private String phone;

    /**
     * 商户地址
     */
    @NotBlank(message = "商户地址不能为空")
    private String address;

    /**
     * 商户描述
     */
    private String description;
}
