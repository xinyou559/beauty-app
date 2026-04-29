package com.beauty.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 服务项目实体类
 *
 * @author 后端开发团队
 * @version 1.0.0
 * <p>
 * 表名：t_service_item
 * 说明：存储服务项目基本信息
 * </p>
 */
@Data
@TableName("t_service_item")
public class ServiceItem implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 服务项目ID
     */
    @TableId(value = "service_id", type = IdType.ASSIGN_ID)
    private String serviceId;

    /**
     * 服务名称
     */
    @TableField("name")
    private String name;

    /**
     * 服务描述
     */
    @TableField("description")
    private String description;

    /**
     * 售价（分）
     */
    @TableField("price")
    private Long price;

    /**
     * 划线价（分）
     */
    @TableField("original_price")
    private Long originalPrice;

    /**
     * 服务时长（分钟）
     */
    @TableField("duration")
    private Integer duration;

    /**
     * 分类
     */
    @TableField("category")
    private String category;

    /**
     * 封面图URL
     */
    @TableField("cover_image")
    private String coverImage;

    /**
     * 详情图URL列表（JSON数组存储）
     */
    @TableField("detail_images")
    private String detailImages;

    /**
     * 所属商户ID
     */
    @TableField("merchant_id")
    private String merchantId;

    /**
     * 排序权重
     */
    @TableField("sort_order")
    private Integer sortOrder;

    /**
     * 服务状态：ENABLED-上架，DISABLED-下架
     */
    @TableField("status")
    private String status;

    /**
     * 创建时间
     */
    @TableField(value = "created_at", fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    /**
     * 更新时间
     */
    @TableField(value = "updated_at", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;

    /**
     * 逻辑删除标记：0-未删除，1-已删除
     */
    @TableLogic
    @TableField("deleted")
    private Integer deleted;
}
