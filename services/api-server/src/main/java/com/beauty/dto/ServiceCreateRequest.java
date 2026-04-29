package com.beauty.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.util.List;

/**
 * 服务项目创建请求DTO
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class ServiceCreateRequest {

    /**
     * 服务名称
     */
    @NotBlank(message = "服务名称不能为空")
    private String name;

    /**
     * 服务描述
     */
    private String description;

    /**
     * 售价（分）
     */
    @NotNull(message = "售价不能为空")
    @Positive(message = "售价必须大于0")
    private Long price;

    /**
     * 划线价（分）
     */
    private Long originalPrice;

    /**
     * 服务时长（分钟）
     */
    @NotNull(message = "服务时长不能为空")
    @Positive(message = "服务时长必须大于0")
    private Integer duration;

    /**
     * 分类
     */
    @NotBlank(message = "分类不能为空")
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
    @NotBlank(message = "所属商户ID不能为空")
    private String merchantId;

    /**
     * 排序权重
     */
    private Integer sortOrder;
}
