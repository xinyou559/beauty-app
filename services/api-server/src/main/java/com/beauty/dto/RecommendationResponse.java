package com.beauty.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 推荐响应DTO
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class RecommendationResponse {

    /**
     * 推荐ID
     */
    private String recommendationId;

    /**
     * 推荐标题
     */
    private String title;

    /**
     * 推荐类型
     */
    private String type;

    /**
     * 推荐图片URL
     */
    private String imageUrl;

    /**
     * 推荐描述
     */
    private String description;

    /**
     * 关联ID
     */
    private String refId;

    /**
     * 排序权重
     */
    private Integer sortOrder;

    /**
     * 推荐状态
     */
    private String status;

    /**
     * 创建时间
     */
    private LocalDateTime createdAt;
}
