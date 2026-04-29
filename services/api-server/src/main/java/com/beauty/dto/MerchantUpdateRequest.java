package com.beauty.dto;

import lombok.Data;

/**
 * 商户更新请求DTO
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class MerchantUpdateRequest {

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
}
