package com.beauty.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * Banner响应DTO
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class BannerResponse {

    /**
     * Banner ID
     */
    private String bannerId;

    /**
     * Banner标题
     */
    private String title;

    /**
     * Banner图片URL
     */
    private String imageUrl;

    /**
     * 点击跳转链接
     */
    private String linkUrl;

    /**
     * 跳转类型
     */
    private String linkType;

    /**
     * 小程序页面路径
     */
    private String pagePath;

    /**
     * 排序权重
     */
    private Integer sortOrder;

    /**
     * Banner状态
     */
    private String status;

    /**
     * 开始展示时间
     */
    private LocalDateTime startTime;

    /**
     * 结束展示时间
     */
    private LocalDateTime endTime;

    /**
     * 创建时间
     */
    private LocalDateTime createdAt;
}
