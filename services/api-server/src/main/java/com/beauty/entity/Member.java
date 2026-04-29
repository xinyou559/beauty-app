package com.beauty.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 会员实体类
 * 用户会员信息，包含余额、成长值、所属等级等
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
@TableName("member")
public class Member implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 会员记录唯一标识ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 关联的用户ID
     */
    private Long userId;

    /**
     * 当前会员等级ID
     */
    private Long levelId;

    /**
     * 会员余额（单位：分）
     */
    private Long balance;

    /**
     * 累计充值金额（单位：分）
     */
    private Long totalRecharge;

    /**
     * 累计消费金额（单位：分）
     */
    private Long totalConsume;

    /**
     * 当前成长值
     */
    private Long growthValue;

    /**
     * 成为会员的时间
     */
    private LocalDateTime memberTime;

    /**
     * 等级升级时间
     */
    private LocalDateTime levelUpgradeTime;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 逻辑删除标记：0-未删除，1-已删除
     */
    @TableLogic
    private Integer deleted;
}
