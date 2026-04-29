package com.beauty.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 分销关系实体类
 * 记录用户之间的推荐关系（A推荐B）
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
@TableName("distribution_relation")
public class DistributionRelation implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 关系唯一标识ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 推荐人用户ID（A）
     */
    private Long referrerId;

    /**
     * 被推荐人用户ID（B）
     */
    private Long referredId;

    /**
     * 推荐码（用于绑定关系）
     */
    private String referralCode;

    /**
     * 绑定来源：小程序分享链接、邀请码等
     */
    private String source;

    /**
     * 绑定时间
     */
    private LocalDateTime bindTime;

    /**
     * 关联的第一个订单ID（用于计算佣金）
     */
    private Long firstOrderId;

    /**
     * 是否已计算过首单佣金
     */
    private Boolean commissionCalculated;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 逻辑删除标记：0-未删除，1-已删除
     */
    @TableLogic
    private Integer deleted;
}
