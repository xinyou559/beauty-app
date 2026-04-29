package com.beauty.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.beauty.entity.DistributionRelation;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 分销关系Mapper接口
 * 提供分销关系的数据库访问操作
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Mapper
public interface DistributionRelationMapper extends BaseMapper<DistributionRelation> {

    /**
     * 根据推荐码查询分销关系
     *
     * @param referralCode 推荐码
     * @return 分销关系
     */
    @Select("SELECT * FROM distribution_relation WHERE referral_code = #{referralCode} AND deleted = 0 LIMIT 1")
    DistributionRelation selectByReferralCode(@Param("referralCode") String referralCode);

    /**
     * 根据被推荐人ID查询分销关系
     *
     * @param referredId 被推荐人ID
     * @return 分销关系
     */
    @Select("SELECT * FROM distribution_relation WHERE referred_id = #{referredId} AND deleted = 0 LIMIT 1")
    DistributionRelation selectByReferredId(@Param("referredId") Long referredId);

    /**
     * 根据推荐人ID查询被推荐人数量
     *
     * @param referrerId 推荐人ID
     * @return 被推荐人数量
     */
    @Select("SELECT COUNT(*) FROM distribution_relation WHERE referrer_id = #{referrerId} AND deleted = 0")
    Long countByReferrerId(@Param("referrerId") Long referrerId);
}
