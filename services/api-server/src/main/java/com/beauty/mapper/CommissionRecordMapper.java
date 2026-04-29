package com.beauty.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.beauty.entity.CommissionRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 佣金记录Mapper接口
 * 提供佣金记录的数据库访问操作
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Mapper
public interface CommissionRecordMapper extends BaseMapper<CommissionRecord> {

    /**
     * 根据推荐人ID查询佣金记录列表（分页）
     *
     * @param referrerId 推荐人ID
     * @param offset 偏移量
     * @param limit 每页数量
     * @return 佣金记录列表
     */
    List<CommissionRecord> selectByReferrerIdWithPage(@Param("referrerId") Long referrerId,
                                                       @Param("offset") Long offset,
                                                       @Param("limit") Integer limit);

    /**
     * 根据推荐人ID和状态查询佣金总额
     *
     * @param referrerId 推荐人ID
     * @param status 佣金状态
     * @return 佣金总额（分）
     */
    @Select("SELECT COALESCE(SUM(amount), 0) FROM commission_record " +
            "WHERE referrer_id = #{referrerId} AND status = #{status} AND deleted = 0")
    Long sumAmountByReferrerIdAndStatus(@Param("referrerId") Long referrerId,
                                         @Param("status") Integer status);

    /**
     * 根据订单ID查询佣金记录
     *
     * @param orderId 订单ID
     * @return 佣金记录
     */
    @Select("SELECT * FROM commission_record WHERE order_id = #{orderId} AND deleted = 0 LIMIT 1")
    CommissionRecord selectByOrderId(@Param("orderId") Long orderId);

    /**
     * 根据被推荐人ID查询佣金记录列表
     *
     * @param referredId 被推荐人ID
     * @return 佣金记录列表
     */
    List<CommissionRecord> selectByReferredId(@Param("referredId") Long referredId);
}
