package com.beauty.controller;

import com.beauty.common.Result;
import com.beauty.dto.*;
import com.beauty.service.RefundService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 退款控制器
 * 处理退款相关的API请求
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Slf4j
@RestController
@RequestMapping("/refund")
@RequiredArgsConstructor
public class RefundController {

    private final RefundService refundService;

    /**
     * 申请退款
     *
     * @param applyDTO 退款申请信息
     * @return 退款记录信息
     */
    @PostMapping("/apply")
    public Result<RefundVO> applyRefund(@Valid @RequestBody RefundApplyDTO applyDTO) {
        log.info("用户申请退款: orderId={}, userId={}, reason={}",
            applyDTO.getOrderId(), applyDTO.getUserId(), applyDTO.getReason());
        RefundVO refundVO = refundService.applyRefund(applyDTO);
        return Result.success(refundVO);
    }

    /**
     * 审核退款申请
     *
     * @param auditDTO 审核信息
     * @return 退款记录信息
     */
    @PostMapping("/audit")
    public Result<RefundVO> auditRefund(@Valid @RequestBody RefundAuditDTO auditDTO) {
        log.info("审核退款申请: refundId={}, reviewerId={}, approved={}",
            auditDTO.getRefundId(), auditDTO.getReviewerId(), auditDTO.getApproved());
        RefundVO refundVO = refundService.auditRefund(auditDTO);
        return Result.success(refundVO);
    }

    /**
     * 执行退款
     *
     * @param refundId 退款记录ID
     * @param operatorId 操作者ID
     * @return 退款记录信息
     */
    @PostMapping("/{refundId}/execute")
    public Result<RefundVO> executeRefund(
            @PathVariable Long refundId,
            @RequestParam Long operatorId) {
        log.info("执行退款: refundId={}, operatorId={}", refundId, operatorId);
        RefundVO refundVO = refundService.executeRefund(refundId, operatorId);
        return Result.success(refundVO);
    }

    /**
     * 获取退款记录详情
     *
     * @param refundId 退款记录ID
     * @return 退款记录信息
     */
    @GetMapping("/{refundId}")
    public Result<RefundVO> getRefundById(@PathVariable Long refundId) {
        RefundVO refundVO = refundService.getRefundById(refundId);
        return Result.success(refundVO);
    }

    /**
     * 获取用户的退款记录列表
     *
     * @param userId 用户ID
     * @param page 页码，默认1
     * @param pageSize 每页数量，默认20
     * @return 退款记录列表
     */
    @GetMapping("/user/{userId}")
    public Result<List<RefundVO>> getUserRefunds(
            @PathVariable Long userId,
            @RequestParam(required = false, defaultValue = "1") Integer page,
            @RequestParam(required = false, defaultValue = "20") Integer pageSize) {
        List<RefundVO> refunds = refundService.getUserRefunds(userId, page, pageSize);
        return Result.success(refunds);
    }

    /**
     * 获取待处理的退款申请列表（后台管理）
     *
     * @param page 页码，默认1
     * @param pageSize 每页数量，默认20
     * @return 退款记录列表
     */
    @GetMapping("/pending")
    public Result<List<RefundVO>> getPendingRefunds(
            @RequestParam(required = false, defaultValue = "1") Integer page,
            @RequestParam(required = false, defaultValue = "20") Integer pageSize) {
        List<RefundVO> refunds = refundService.getPendingRefunds(page, pageSize);
        return Result.success(refunds);
    }

    /**
     * 根据订单ID查询退款记录
     *
     * @param orderId 订单ID
     * @return 退款记录信息
     */
    @GetMapping("/order/{orderId}")
    public Result<RefundVO> getRefundByOrderId(@PathVariable Long orderId) {
        RefundVO refundVO = refundService.getRefundByOrderId(orderId);
        return Result.success(refundVO);
    }
}
