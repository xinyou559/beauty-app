package com.beauty.dto;

import com.beauty.entity.Member;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 会员视图对象
 * 用于API返回给前端的会员信息
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class MemberVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 会员ID
     */
    private Long id;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 当前会员等级ID
     */
    private Long levelId;

    /**
     * 当前会员等级名称
     */
    private String levelName;

    /**
     * 当前会员等级图标
     */
    private String levelIconUrl;

    /**
     * 会员折扣比例（0-100）
     */
    private Integer discountPercent;

    /**
     * 会员余额（单位：元）
     */
    private java.math.BigDecimal balance;

    /**
     * 累计充值金额（单位：元）
     */
    private java.math.BigDecimal totalRecharge;

    /**
     * 累计消费金额（单位：元）
     */
    private java.math.BigDecimal totalConsume;

    /**
     * 当前成长值
     */
    private Long growthValue;

    /**
     * 成为会员时间
     */
    private LocalDateTime memberTime;

    /**
     * 等级升级时间
     */
    private LocalDateTime levelUpgradeTime;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 从实体转换到视图对象
     *
     * @param member 会员实体
     * @param levelName 等级名称
     * @param levelIconUrl 等级图标
     * @return 会员视图对象
     */
    public static MemberVO fromEntity(Member member, String levelName, String levelIconUrl) {
        if (member == null) {
            return null;
        }
        MemberVO vo = new MemberVO();
        vo.setId(member.getId());
        vo.setUserId(member.getUserId());
        vo.setLevelId(member.getLevelId());
        vo.setLevelName(levelName);
        vo.setLevelIconUrl(levelIconUrl);
        vo.setBalance(member.getBalance() != null ?
            new java.math.BigDecimal(member.getBalance()).divide(new java.math.BigDecimal(100)) : null);
        vo.setTotalRecharge(member.getTotalRecharge() != null ?
            new java.math.BigDecimal(member.getTotalRecharge()).divide(new java.math.BigDecimal(100)) : null);
        vo.setTotalConsume(member.getTotalConsume() != null ?
            new java.math.BigDecimal(member.getTotalConsume()).divide(new java.math.BigDecimal(100)) : null);
        vo.setGrowthValue(member.getGrowthValue());
        vo.setMemberTime(member.getMemberTime());
        vo.setLevelUpgradeTime(member.getLevelUpgradeTime());
        vo.setCreateTime(member.getCreateTime());
        return vo;
    }
}
