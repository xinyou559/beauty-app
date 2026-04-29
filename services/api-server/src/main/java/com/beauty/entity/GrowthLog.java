package com.beauty.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.beauty.enums.GrowthType;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 成长值变动日志实体类
 * 记录用户成长值的每一笔变动，用于审计和明细查询
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
@TableName("growth_log")
public class GrowthLog implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 日志唯一标识ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 关联的用户ID
     */
    private Long userId;

    /**
     * 关联的会员ID
     */
    private Long memberId;

    /**
     * 变动类型：1-充值增加，2-消费增加，3-退款扣减，4-等级调整
     * @see GrowthType
     */
    private Integer type;

    /**
     * 变动成长值，正数表示增加，负数表示扣减
     */
    private Long amount;

    /**
     * 变动前成长值
     */
    private Long growthBefore;

    /**
     * 变动后成长值
     */
    private Long growthAfter;

    /**
     * 关联的业务单号（如订单号、充值单号等）
     */
    private String businessNo;

    /**
     * 变动描述/备注
     */
    private String description;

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

    /**
     * 获取变动类型枚举
     *
     * @return 变动类型枚举
     */
    public GrowthType getTypeEnum() {
        return GrowthType.getByCode(this.type);
    }

    /**
     * 设置变动类型枚举
     *
     * @param type 变动类型枚举
     */
    public void setTypeEnum(GrowthType type) {
        this.type = type != null ? type.getCode() : null;
    }
}
