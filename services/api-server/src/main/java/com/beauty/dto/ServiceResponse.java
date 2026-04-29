package com.beauty.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 服务项目响应DTO
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class ServiceResponse {

    /**
     * 服务项目ID
     */
    private String serviceId;

    /**
     * 服务名称
     */
    private String name;

    /**
     * 服务描述
     */
    private String description;

    /**
     * 售价（分）
     */
    private Long price;

    /**
     * 划线价（分）
     */
    private Long originalPrice;

    /**
     * 服务时长（分钟）
     */
    private Integer duration;

    /**
     * 分类
     */
    private String category;

    /**
     * 封面图URL
     */
    private String coverImage;

    /**
     * 详情图URL列表
     */
    private List<String> detailImages;

    /**
     * 所属商户ID
     */
    private String merchantId;

    /**
     * 排序权重
     */
    private Integer sortOrder;

    /**
     * 服务状态
     */
    private String status;

    /**
     * 创建时间
     */
    private LocalDateTime createdAt;
}
