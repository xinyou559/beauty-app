package com.beauty.service.impl;

import com.beauty.common.BusinessException;
import com.beauty.dto.*;
import com.beauty.entity.*;
import com.beauty.enums.*;
import com.beauty.mapper.*;
import com.beauty.service.MemberService;
import com.beauty.service.RefundService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 退款服务实现类
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class RefundServiceImpl implements RefundService {

    private final RefundMapper refundMapper;
    private final OrderMapper orderMapper;
    private final MemberService memberService;

    /**
     * 申请退款
     */
    @Override
    @Transactional
    public RefundVO applyRefund(RefundApplyDTO applyDTO) {
        // 检查订单是否存在且状态正确
        Order order = orderMapper.selectById(applyDTO.getOrderId());
        if (order == null) {
            throw new BusinessException("订单不存在");
        }

        if (!order.getUserId().equals(applyDTO.getUserId())) {
            throw new BusinessException("无权对此订单申请退款");
        }

        // 只有已支付但未完成的订单才能申请退款
        Integer[] allowedStatuses = {
            OrderStatus.PAID.getCode(),
            OrderStatus.ASSIGNED.getCode(),
            OrderStatus.CONFIRMED.getCode()
        };
        boolean canRefund = false;
        for (Integer status : allowedStatuses) {
            if (status.equals(order.getStatus())) {
                canRefund = true;
                break;
            }
        }
        if (!canRefund) {
            throw new BusinessException("此订单状态不支持退款");
        }

        // 检查是否已有退款申请
        Refund existingRefund = refundMapper.selectByOrderId(applyDTO.getOrderId());
        if (existingRefund != null) {
            throw new BusinessException("此订单已有退款申请");
        }

        // 创建退款记录
        Refund refund = new Refund();
        refund.setOrderId(order.getId());
        refund.setOrderNo(order.getOrderNo());
        refund.setUserId(applyDTO.getUserId());
        refund.setTypeEnum(RefundType.USER_REQUEST);
        refund.setApplyAmount(order.getPayAmount());
        refund.setRefundAmount(order.getPayAmount()); // 默认全额退款
        refund.setStatusEnum(RefundStatus.PENDING);
        refund.setReason(applyDTO.getReason());
        refund.setUserRemark(applyDTO.getUserRemark());
        refundMapper.insert(refund);

        // 更新订单状态为退款中（如果订单是已支付状态）
        if (order.getStatus().equals(OrderStatus.PAID.getCode()) ||
            order.getStatus().equals(OrderStatus.ASSIGNED.getCode()) ||
            order.getStatus().equals(OrderStatus.CONFIRMED.getCode())) {
            // 不在这里修改订单状态，等退款审核通过后再修改
        }

        log.info("用户申请退款成功: refundId={}, orderId={}, userId={}",
            refund.getId(), order.getId(), applyDTO.getUserId());
        return RefundVO.fromEntity(refund);
    }

    /**
     * 审核退款申请
     */
    @Override
    @Transactional
    public RefundVO auditRefund(RefundAuditDTO auditDTO) {
        Refund refund = refundMapper.selectById(auditDTO.getRefundId());
        if (refund == null) {
            throw new BusinessException("退款记录不存在");
        }

        if (!refund.getStatus().equals(RefundStatus.PENDING.getCode())) {
            throw new BusinessException("此退款申请不是待处理状态");
        }

        refund.setReviewerId(auditDTO.getReviewerId());
        refund.setReviewTime(LocalDateTime.now());
        refund.setAdminRemark(auditDTO.getAdminRemark());

        if (auditDTO.getApproved()) {
            // 审核通过，更新状态为审核通过
            refund.setStatusEnum(RefundStatus.APPROVED);
            log.info("退款审核通过: refundId={}, reviewerId={}", refund.getId(), auditDTO.getReviewerId());
        } else {
            // 审核拒绝
            refund.setStatusEnum(RefundStatus.REJECTED);
            log.info("退款审核拒绝: refundId={}, reviewerId={}, reason={}",
                refund.getId(), auditDTO.getReviewerId(), auditDTO.getAdminRemark());
        }

        refundMapper.updateById(refund);
        return RefundVO.fromEntity(refund);
    }

    /**
     * 执行退款
     */
    @Override
    @Transactional
    public RefundVO executeRefund(Long refundId, Long operatorId) {
        Refund refund = refundMapper.selectById(refundId);
        if (refund == null) {
            throw new BusinessException("退款记录不存在");
        }

        if (!refund.getStatus().equals(RefundStatus.APPROVED.getCode())) {
            throw new BusinessException("此退款申请未通过审核");
        }

        // TODO: 调用微信支付退款接口
        // 这里简化处理，假设退款成功
        String refundNo = "REF" + System.currentTimeMillis();

        refund.setStatusEnum(RefundStatus.REFUNDING);
        refund.setRefundTime(LocalDateTime.now());
        refund.setRefundNo(refundNo);
        refundMapper.updateById(refund);

        // 更新订单状态
        Order order = orderMapper.selectById(refund.getOrderId());
        if (order != null) {
            Integer fromStatus = order.getStatus();
            order.setStatus(OrderStatus.REFUNDED.getCode());
            order.setRefundTime(LocalDateTime.now());
            orderMapper.updateById(order);

            // 记录订单事件
            OrderEvent event = new OrderEvent();
            event.setOrderId(order.getId());
            event.setEventType("REFUND");
            event.setFromStatus(fromStatus);
            event.setToStatus(OrderStatus.REFUNDED.getCode());
            event.setOperatorType("ADMIN");
            event.setOperatorId(operatorId);
            event.setDescription("退款完成");
            // orderEventMapper.insert(event); // TODO: 注入并使用
        }

        // 如果订单使用了余额支付，需要退还余额给用户
        if (order != null && order.getBalancePayAmount() != null && order.getBalancePayAmount() > 0) {
            // 退还余额
            memberService.addGrowth(order.getUserId(), order.getBalancePayAmount(),
                GrowthType.REFUND.getCode(), order.getOrderNo(), "退款退还余额");
        }

        // 更新退款状态为已完成
        refund.setStatusEnum(RefundStatus.COMPLETED);
        refundMapper.updateById(refund);

        log.info("退款执行成功: refundId={}, refundNo={}", refund.getId(), refundNo);
        return RefundVO.fromEntity(refund);
    }

    /**
     * 获取退款记录详情
     */
    @Override
    public RefundVO getRefundById(Long refundId) {
        Refund refund = refundMapper.selectById(refundId);
        if (refund == null) {
            throw new BusinessException("退款记录不存在");
        }
        return RefundVO.fromEntity(refund);
    }

    /**
     * 获取用户的退款记录列表
     */
    @Override
    public List<RefundVO> getUserRefunds(Long userId, Integer page, Integer pageSize) {
        page = page != null && page > 0 ? page : 1;
        pageSize = pageSize != null && pageSize > 0 ? pageSize : 20;
        Long offset = (long) (page - 1) * pageSize;

        List<Refund> refunds = refundMapper.selectByUserIdWithPage(userId, offset, pageSize);
        return refunds.stream()
            .map(RefundVO::fromEntity)
            .collect(Collectors.toList());
    }

    /**
     * 获取待处理的退款申请列表
     */
    @Override
    public List<RefundVO> getPendingRefunds(Integer page, Integer pageSize) {
        page = page != null && page > 0 ? page : 1;
        pageSize = pageSize != null && pageSize > 0 ? pageSize : 20;
        Long offset = (long) (page - 1) * pageSize;

        List<Refund> refunds = refundMapper.selectByStatusWithPage(
            RefundStatus.PENDING.getCode(), offset, pageSize);
        return refunds.stream()
            .map(RefundVO::fromEntity)
            .collect(Collectors.toList());
    }

    /**
     * 根据订单ID查询退款记录
     */
    @Override
    public RefundVO getRefundByOrderId(Long orderId) {
        Refund refund = refundMapper.selectByOrderId(orderId);
        if (refund == null) {
            return null;
        }
        return RefundVO.fromEntity(refund);
    }
}
