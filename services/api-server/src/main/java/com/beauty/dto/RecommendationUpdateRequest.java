package com.beauty.dto;

import lombok.Data;

/**
 * 推荐更新请求DTO
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class RecommendationUpdateRequest {

    /**
     * 推荐标题
     */
    private String title;

    /**
     * 推荐类型：SERVICE-服务推荐，BANNER-内容推荐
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
     * 关联ID（服务ID或内容ID）
     */
    private String refId;

    /**
     * 排序权重
     */
    private Integer sortOrder;
}
