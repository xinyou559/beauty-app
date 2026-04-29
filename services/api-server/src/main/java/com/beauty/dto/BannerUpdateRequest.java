package com.beauty.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * Banner更新请求DTO
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class BannerUpdateRequest {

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
     * 跳转类型：NONE-无跳转，H5-网页，MINIAPP-小程序页面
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
     * 开始展示时间
     */
    private LocalDateTime startTime;

    /**
     * 结束展示时间
     */
    private LocalDateTime endTime;
}
