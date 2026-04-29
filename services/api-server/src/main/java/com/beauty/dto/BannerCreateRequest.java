package com.beauty.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * Banner创建请求DTO
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class BannerCreateRequest {

    /**
     * Banner标题
     */
    @NotBlank(message = "Banner标题不能为空")
    private String title;

    /**
     * Banner图片URL
     */
    @NotBlank(message = "Banner图片URL不能为空")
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
