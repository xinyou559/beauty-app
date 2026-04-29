package com.beauty.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.beauty.enums.MemberLevelStatus;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 会员等级实体类
 * 定义平台的会员等级体系，包含升级门槛、折扣比例等配置
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
@TableName("member_level")
public class MemberLevel implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 会员等级唯一标识ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 等级名称，如"普通会员"、"黄金会员"、"钻石会员"
     */
    private String levelName;

    /**
     * 等级图标URL
     */
    private String iconUrl;

    /**
     * 等级排序，数字越小等级越高
     */
    private Integer levelSort;

    /**
     * 升级门槛-累计充值金额（单位：分），达到此金额可升级到此等级
     */
    private Long rechargeThreshold;

    /**
     * 升级门槛-累计消费金额（单位：分），达到此金额可升级到此等级
     */
    private Long consumeThreshold;

    /**
     * 会员折扣比例（0-100），如80表示8折
     */
    private Integer discountPercent;

    /**
     * 等级状态：0-禁用，1-启用
     * @see MemberLevelStatus
     */
    private Integer status;

    /**
     * 备注说明
     */
    private String remark;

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

    /**
     * 获取等级状态枚举
     *
     * @return 等级状态枚举
     */
    public MemberLevelStatus getStatusEnum() {
        return MemberLevelStatus.getByCode(this.status);
    }

    /**
     * 设置等级状态枚举
     *
     * @param status 状态枚举
     */
    public void setStatusEnum(MemberLevelStatus status) {
        this.status = status != null ? status.getCode() : null;
    }

    /**
     * 获取折扣比例（BigDecimal格式）
     *
     * @return 折扣比例
     */
    public BigDecimal getDiscountPercentDecimal() {
        return discountPercent != null ? new BigDecimal(discountPercent).divide(new BigDecimal(100)) : null;
    }
}
