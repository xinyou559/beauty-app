package com.beauty.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.beauty.entity.Order;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 订单Mapper接口
 * 提供订单数据的数据库访问操作
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Mapper
public interface OrderMapper extends BaseMapper<Order> {

    /**
     * 根据订单编号查询订单
     *
     * @param orderNo 订单编号
     * @return 订单信息
     */
    @Select("SELECT * FROM orders WHERE order_no = #{orderNo} AND deleted = 0 LIMIT 1")
    Order selectByOrderNo(@Param("orderNo") String orderNo);

    /**
     * 根据用户ID查询订单列表（分页）
     *
     * @param userId 用户ID
     * @param offset 偏移量
     * @param limit 每页数量
     * @return 订单列表
     */
    List<Order> selectByUserIdWithPage(@Param("userId") Long userId,
                                       @Param("offset") Long offset,
                                       @Param("limit") Integer limit);

    /**
     * 根据用户ID和状态查询订单列表（分页）
     *
     * @param userId 用户ID
     * @param status 订单状态
     * @param offset 偏移量
     * @param limit 每页数量
     * @return 订单列表
     */
    List<Order> selectByUserIdAndStatusWithPage(@Param("userId") Long userId,
                                                 @Param("status") Integer status,
                                                 @Param("offset") Long offset,
                                                 @Param("limit") Integer limit);

    /**
     * 查询技师的冲突订单（同一技师同一时段有已支付/已分配/已确认的订单）
     *
     * @param technicianId 技师ID
     * @param appointmentDate 预约日期
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param excludeOrderId 排除的订单ID（用于更新订单时排除自身）
     * @return 冲突订单数量
     */
    @Select("SELECT COUNT(*) FROM orders WHERE technician_id = #{technicianId} " +
            "AND DATE(appointment_date) = DATE(#{appointmentDate}) " +
            "AND start_time < #{endTime} AND end_time > #{startTime} " +
            "AND status IN (2, 3, 4) " +
            "AND deleted = 0 " +
            "AND (#{excludeOrderId} IS NULL OR id != #{excludeOrderId})")
    Long countConflictOrders(@Param("technicianId") Long technicianId,
                            @Param("appointmentDate") LocalDateTime appointmentDate,
                            @Param("startTime") String startTime,
                            @Param("endTime") String endTime,
                            @Param("excludeOrderId") Long excludeOrderId);

    /**
     * 根据商户ID查询订单列表（分页）
     *
     * @param merchantId 商户ID
     * @param offset 偏移量
     * @param limit 每页数量
     * @return 订单列表
     */
    List<Order> selectByMerchantIdWithPage(@Param("merchantId") Long merchantId,
                                            @Param("offset") Long offset,
                                            @Param("limit") Integer limit);

    /**
     * 根据商户ID和状态查询订单列表（分页）
     *
     * @param merchantId 商户ID
     * @param status 订单状态
     * @param offset 偏移量
     * @param limit 每页数量
     * @return 订单列表
     */
    List<Order> selectByMerchantIdAndStatusWithPage(@Param("merchantId") Long merchantId,
                                                     @Param("status") Integer status,
                                                     @Param("offset") Long offset,
                                                     @Param("limit") Integer limit);
}
