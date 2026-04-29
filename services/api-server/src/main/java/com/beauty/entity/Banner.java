package com.beauty.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Banner实体类
 *
 * @author 后端开发团队
 * @version 1.0.0
 * <p>
 * 表名：t_banner
 * 说明：存储运营Banner信息
 * </p>
 */
@Data
@TableName("t_banner")
public class Banner implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * Banner ID
     */
    @TableId(value = "banner_id", type = IdType.ASSIGN_ID)
    private String bannerId;

    /**
     * Banner标题
     */
    @TableField("title")
    private String title;

    /**
     * Banner图片URL
     */
    @TableField("image_url")
    private String imageUrl;

    /**
     * 点击跳转链接
     */
    @TableField("link_url")
    private String linkUrl;

    /**
     * 跳转类型：NONE-无跳转，H5-网页，MINIAPP-小程序页面
     */
    @TableField("link_type")
    private String linkType;

    /**
     * 小程序页面路径
     */
    @TableField("page_path")
    private String pagePath;

    /**
     * 排序权重（越大越靠前）
     */
    @TableField("sort_order")
    private Integer sortOrder;

    /**
     * Banner状态：ENABLED-启用，DISABLED-禁用
     */
    @TableField("status")
    private String status;

    /**
     * 开始展示时间
     */
    @TableField("start_time")
    private LocalDateTime startTime;

    /**
     * 结束展示时间
     */
    @TableField("end_time")
    private LocalDateTime endTime;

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
