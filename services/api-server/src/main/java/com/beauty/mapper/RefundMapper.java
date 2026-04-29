package com.beauty.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.beauty.entity.Refund;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 退款记录Mapper接口
 * 提供退款记录的数据库访问操作
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Mapper
public interface RefundMapper extends BaseMapper<Refund> {

    /**
     * 根据订单ID查询退款记录
     *
     * @param orderId 订单ID
     * @return 退款记录
     */
    @Select("SELECT * FROM refund WHERE order_id = #{orderId} AND deleted = 0 LIMIT 1")
    Refund selectByOrderId(@Param("orderId") Long orderId);

    /**
     * 根据用户ID查询退款记录列表（分页）
     *
     * @param userId 用户ID
     * @param offset 偏移量
     * @param limit 每页数量
     * @return 退款记录列表
     */
    List<Refund> selectByUserIdWithPage(@Param("userId") Long userId,
                                        @Param("offset") Long offset,
                                        @Param("limit") Integer limit);

    /**
     * 根据状态查询退款记录列表（分页）
     *
     * @param status 退款状态
     * @param offset 偏移量
     * @param limit 每页数量
     * @return 退款记录列表
     */
    List<Refund> selectByStatusWithPage(@Param("status") Integer status,
                                        @Param("offset") Long offset,
                                        @Param("limit") Integer limit);
}
