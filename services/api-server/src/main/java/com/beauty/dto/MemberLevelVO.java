package com.beauty.dto;

import com.beauty.entity.MemberLevel;
import com.beauty.enums.MemberLevelStatus;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 会员等级视图对象
 * 用于API返回给前端的会员等级信息
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class MemberLevelVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 等级ID
     */
    private Long id;

    /**
     * 等级名称
     */
    private String levelName;

    /**
     * 等级图标URL
     */
    private String iconUrl;

    /**
     * 等级排序
     */
    private Integer levelSort;

    /**
     * 升级门槛-累计充值金额（单位：元）
     */
    private BigDecimal rechargeThreshold;

    /**
     * 升级门槛-累计消费金额（单位：元）
     */
    private BigDecimal consumeThreshold;

    /**
     * 折扣比例（0-100）
     */
    private Integer discountPercent;

    /**
     * 等级状态
     */
    private Integer status;

    /**
     * 等级状态描述
     */
    private String statusDesc;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 从实体转换到视图对象
     *
     * @param level 会员等级实体
     * @return 会员等级视图对象
     */
    public static MemberLevelVO fromEntity(MemberLevel level) {
        if (level == null) {
            return null;
        }
        MemberLevelVO vo = new MemberLevelVO();
        vo.setId(level.getId());
        vo.setLevelName(level.getLevelName());
        vo.setIconUrl(level.getIconUrl());
        vo.setLevelSort(level.getLevelSort());
        vo.setRechargeThreshold(level.getRechargeThreshold() != null ?
            new BigDecimal(level.getRechargeThreshold()).divide(new BigDecimal(100)) : null);
        vo.setConsumeThreshold(level.getConsumeThreshold() != null ?
            new BigDecimal(level.getConsumeThreshold()).divide(new BigDecimal(100)) : null);
        vo.setDiscountPercent(level.getDiscountPercent());
        vo.setStatus(level.getStatus());
        vo.setStatusDesc(level.getStatusEnum() != null ? level.getStatusEnum().getDescription() : null);
        vo.setRemark(level.getRemark());
        vo.setCreateTime(level.getCreateTime());
        return vo;
    }
}
