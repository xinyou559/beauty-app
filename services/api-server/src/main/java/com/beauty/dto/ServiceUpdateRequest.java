package com.beauty.dto;

import lombok.Data;

import java.util.List;

/**
 * 服务项目更新请求DTO
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class ServiceUpdateRequest {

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
     * 排序权重
     */
    private Integer sortOrder;
}
