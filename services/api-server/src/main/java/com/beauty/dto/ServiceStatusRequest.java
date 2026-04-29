package com.beauty.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 服务项目状态更新请求DTO
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class ServiceStatusRequest {

    /**
     * 服务状态：ENABLED-上架，DISABLED-下架
     */
    @NotBlank(message = "状态不能为空")
    private String status;
}
