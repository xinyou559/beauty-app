package com.beauty.service;

import com.beauty.dto.*;

import java.util.List;

/**
 * 订单服务接口
 * 定义订单相关的业务操作
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
public interface OrderService {

    // ==================== Phase 6 订单创建 + 微信支付 ====================

    /**
     * 创建订单
     *
     * @param createDTO 创建订单信息
     * @return 订单视图对象
     */
    OrderVO createOrder(OrderCreateDTO createDTO);

    /**
     * 获取订单详情
     *
     * @param orderId 订单ID
     * @return 订单视图对象
     */
    OrderVO getOrderById(Long orderId);

    /**
     * 获取订单详情（根据订单编号）
     *
     * @param orderNo 订单编号
     * @return 订单视图对象
     */
    OrderVO getOrderByOrderNo(String orderNo);

    /**
     * 获取用户的订单列表
     *
     * @param userId 用户ID
     * @param status 订单状态筛选（可选）
     * @param page 页码
     * @param pageSize 每页数量
     * @return 订单列表
     */
    List<OrderVO> getUserOrders(Long userId, Integer status, Integer page, Integer pageSize);

    /**
     * 微信支付预下单
     *
     * @param requestDTO 支付请求信息
     * @return 预下单结果
     */
    WechatPayResultDTO wechatPayPreOrder(WechatPayRequestDTO requestDTO);

    /**
     * 微信支付回调通知处理
     *
     * @param notifyData 回调数据
     * @return 处理结果
     */
    Boolean wechatPayNotify(String notifyData);

    /**
     * 取消订单
     *
     * @param orderId 订单ID
     * @param userId 用户ID（用于校验）
     */
    void cancelOrder(Long orderId, Long userId);

    // ==================== Phase 7 订单分配 + 确认 + 核销 ====================

    /**
     * 分配订单给商户
     *
     * @param orderId 订单ID
     * @param merchantId 商户ID
     * @param adminId 管理员ID
     * @return 订单视图对象
     */
    OrderVO allocateOrder(Long orderId, Long merchantId, Long adminId);

    /**
     * 技师确认接单
     *
     * @param orderId 订单ID
     * @param technicianId 技师ID
     * @return 订单视图对象
     */
    OrderVO confirmOrder(Long orderId, Long technicianId);

    /**
     * 核销订单（扫码核销）
     *
     * @param verifyCode 核销码
     * @param operatorId 操作者ID
     * @param operatorType 操作者类型
     * @return 订单视图对象
     */
    OrderVO completeOrder(String verifyCode, Long operatorId, String operatorType);

    /**
     * 获取商户的订单列表
     *
     * @param merchantId 商户ID
     * @param status 订单状态筛选（可选）
     * @param page 页码
     * @param pageSize 每页数量
     * @return 订单列表
     */
    List<OrderVO> getMerchantOrders(Long merchantId, Integer status, Integer page, Integer pageSize);

    /**
     * 检查技师时段是否可用
     *
     * @param technicianId 技师ID
     * @param appointmentDate 预约日期
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param excludeOrderId 排除的订单ID（可选，用于更新订单时排除自身）
     * @return 是否可用
     */
    Boolean checkTechnicianAvailable(Long technicianId, String appointmentDate,
                                      String startTime, String endTime, Long excludeOrderId);
}
