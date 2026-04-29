package com.beauty.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 产品推荐实体类
 *
 * @author 后端开发团队
 * @version 1.0.0
 * <p>
 * 表名：t_recommendation
 * 说明：存储产品推荐信息
 * </p>
 */
@Data
@TableName("t_recommendation")
public class Recommendation implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 推荐ID
     */
    @TableId(value = "recommendation_id", type = IdType.ASSIGN_ID)
    private String recommendationId;

    /**
     * 推荐标题
     */
    @TableField("title")
    private String title;

    /**
     * 推荐类型：SERVICE-服务推荐，BANNER-内容推荐
     */
    @TableField("type")
    private String type;

    /**
     * 推荐图片URL
     */
    @TableField("image_url")
    private String imageUrl;

    /**
     * 推荐描述
     */
    @TableField("description")
    private String description;

    /**
     * 关联ID（服务ID或内容ID）
     */
    @TableField("ref_id")
    private String refId;

    /**
     * 排序权重
     */
    @TableField("sort_order")
    private Integer sortOrder;

    /**
     * 推荐状态：ENABLED-启用，DISABLED-禁用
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
