package com.beauty.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.beauty.entity.Settlement;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 商户结算Mapper接口
 * 提供商户结算单的数据库访问操作
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Mapper
public interface SettlementMapper extends BaseMapper<Settlement> {

    /**
     * 根据结算单编号查询
     *
     * @param settlementNo 结算单编号
     * @return 结算单信息
     */
    @Select("SELECT * FROM settlement WHERE settlement_no = #{settlementNo} AND deleted = 0 LIMIT 1")
    Settlement selectBySettlementNo(@Param("settlementNo") String settlementNo);

    /**
     * 根据商户ID查询结算单列表（分页）
     *
     * @param merchantId 商户ID
     * @param offset 偏移量
     * @param limit 每页数量
     * @return 结算单列表
     */
    List<Settlement> selectByMerchantIdWithPage(@Param("merchantId") Long merchantId,
                                                 @Param("offset") Long offset,
                                                 @Param("limit") Integer limit);

    /**
     * 根据状态查询结算单列表（分页）
     *
     * @param status 结算状态
     * @param offset 偏移量
     * @param limit 每页数量
     * @return 结算单列表
     */
    List<Settlement> selectByStatusWithPage(@Param("status") Integer status,
                                             @Param("offset") Long offset,
                                             @Param("limit") Integer limit);

    /**
     * 查询已过结算周期但未结算的订单
     *
     * @param merchantId 商户ID（可选）
     * @param settleDay 结算天数（T+N中的N）
     * @param beforeDate 在此时间之前完成的订单
     * @return 订单ID列表
     */
    @Select("SELECT o.id FROM orders o " +
            "WHERE o.status = 5 " + // COMPLETED
            "AND o.merchant_id = COALESCE(#{merchantId}, o.merchant_id) " +
            "AND o.complete_time < #{beforeDate} " +
            "AND o.deleted = 0 " +
            "AND NOT EXISTS (SELECT 1 FROM merchant_settlement ms WHERE ms.order_id = o.id)")
    List<Long> selectUnsettledOrderIds(@Param("merchantId") Long merchantId,
                                        @Param("settleDay") Integer settleDay,
                                        @Param("beforeDate") LocalDateTime beforeDate);
}
