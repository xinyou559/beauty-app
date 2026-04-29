package com.beauty.dto;

import com.beauty.entity.DistributionRelation;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 分销关系视图对象
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class DistributionRelationVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 关系ID
     */
    private Long id;

    /**
     * 推荐人用户ID
     */
    private Long referrerId;

    /**
     * 推荐人昵称
     */
    private String referrerNickname;

    /**
     * 被推荐人用户ID
     */
    private Long referredId;

    /**
     * 被推荐人昵称
     */
    private String referredNickname;

    /**
     * 推荐码
     */
    private String referralCode;

    /**
     * 绑定来源
     */
    private String source;

    /**
     * 绑定时间
     */
    private LocalDateTime bindTime;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 从实体转换到视图对象
     *
     * @param relation 分销关系实体
     * @return 分销关系视图对象
     */
    public static DistributionRelationVO fromEntity(DistributionRelation relation) {
        if (relation == null) {
            return null;
        }
        DistributionRelationVO vo = new DistributionRelationVO();
        vo.setId(relation.getId());
        vo.setReferrerId(relation.getReferrerId());
        vo.setReferredId(relation.getReferredId());
        vo.setReferralCode(relation.getReferralCode());
        vo.setSource(relation.getSource());
        vo.setBindTime(relation.getBindTime());
        vo.setCreateTime(relation.getCreateTime());
        return vo;
    }
}
