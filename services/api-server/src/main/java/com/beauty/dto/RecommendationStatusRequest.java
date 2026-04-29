package com.beauty.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 推荐状态更新请求DTO
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class RecommendationStatusRequest {

    /**
     * 推荐状态：ENABLED-启用，DISABLED-禁用
     */
    @NotBlank(message = "状态不能为空")
    private String status;
}
