package com.beauty.service;

import com.beauty.dto.*;

import java.util.List;

/**
 * 退款服务接口
 * 定义退款相关的业务操作
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
public interface RefundService {

    /**
     * 申请退款
     *
     * @param applyDTO 退款申请信息
     * @return 退款记录视图对象
     */
    RefundVO applyRefund(RefundApplyDTO applyDTO);

    /**
     * 审核退款申请
     *
     * @param auditDTO 审核信息
     * @return 退款记录视图对象
     */
    RefundVO auditRefund(RefundAuditDTO auditDTO);

    /**
     * 执行退款（调用微信支付退款接口）
     *
     * @param refundId 退款记录ID
     * @param operatorId 操作者ID
     * @return 退款记录视图对象
     */
    RefundVO executeRefund(Long refundId, Long operatorId);

    /**
     * 获取退款记录详情
     *
     * @param refundId 退款记录ID
     * @return 退款记录视图对象
     */
    RefundVO getRefundById(Long refundId);

    /**
     * 获取用户的退款记录列表
     *
     * @param userId 用户ID
     * @param page 页码
     * @param pageSize 每页数量
     * @return 退款记录列表
     */
    List<RefundVO> getUserRefunds(Long userId, Integer page, Integer pageSize);

    /**
     * 获取待处理的退款申请列表（后台管理）
     *
     * @param page 页码
     * @param pageSize 每页数量
     * @return 退款记录列表
     */
    List<RefundVO> getPendingRefunds(Integer page, Integer pageSize);

    /**
     * 根据订单ID查询退款记录
     *
     * @param orderId 订单ID
     * @return 退款记录视图对象
     */
    RefundVO getRefundByOrderId(Long orderId);
}
