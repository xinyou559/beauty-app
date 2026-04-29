package com.beauty.controller;

import com.beauty.common.Result;
import com.beauty.dto.*;
import com.beauty.service.DistributionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 分销控制器
 * 处理分销相关的API请求
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Slf4j
@RestController
@RequestMapping("/distribution")
@RequiredArgsConstructor
public class DistributionController {

    private final DistributionService distributionService;

    // ==================== 分销关系 ====================

    /**
     * 绑定分销关系（通过推荐码）
     *
     * @param userId 被推荐人用户ID
     * @param referralCode 推荐码
     * @param source 来源
     * @return 分销关系信息
     */
    @PostMapping("/bind")
    public Result<DistributionRelationVO> bindRelation(
            @RequestParam Long userId,
            @RequestParam String referralCode,
            @RequestParam(required = false, defaultValue = "share") String source) {
        log.info("绑定分销关系请求: userId={}, referralCode={}, source={}", userId, referralCode, source);
        DistributionRelationVO relation = distributionService.bindRelation(userId, referralCode, source);
        return Result.success(relation);
    }

    /**
     * 获取分销关系
     *
     * @param userId 用户ID
     * @return 分销关系信息
     */
    @GetMapping("/relation/{userId}")
    public Result<DistributionRelationVO> getRelation(@PathVariable Long userId) {
        DistributionRelationVO relation = distributionService.getRelationByUserId(userId);
        return Result.success(relation);
    }

    /**
     * 获取推荐人信息
     *
     * @param userId 用户ID
     * @return 推荐人信息
     */
    @GetMapping("/referrer/{userId}")
    public Result<UserVO> getReferrer(@PathVariable Long userId) {
        UserVO referrer = distributionService.getReferrer(userId);
        return Result.success(referrer);
    }

    /**
     * 获取推荐码
     *
     * @param userId 用户ID
     * @return 推荐码
     */
    @GetMapping("/referral-code/{userId}")
    public Result<String> getReferralCode(@PathVariable Long userId) {
        String code = distributionService.getReferralCode(userId);
        return Result.success(code);
    }

    // ==================== 佣金 ====================

    /**
     * 获取佣金记录列表
     *
     * @param userId 用户ID（推荐人）
     * @param page 页码，默认1
     * @param pageSize 每页数量，默认20
     * @return 佣金记录列表
     */
    @GetMapping("/commissions/{userId}")
    public Result<List<CommissionRecordVO>> getUserCommissions(
            @PathVariable Long userId,
            @RequestParam(required = false, defaultValue = "1") Integer page,
            @RequestParam(required = false, defaultValue = "20") Integer pageSize) {
        List<CommissionRecordVO> commissions = distributionService.getUserCommissions(userId, page, pageSize);
        return Result.success(commissions);
    }

    /**
     * 获取佣金汇总
     *
     * @param userId 用户ID
     * @return 佣金汇总信息
     */
    @GetMapping("/commission-summary/{userId}")
    public Result<CommissionSummaryDTO> getCommissionSummary(@PathVariable Long userId) {
        CommissionSummaryDTO summary = distributionService.getCommissionSummary(userId);
        return Result.success(summary);
    }

    /**
     * 获取被推荐人列表
     *
     * @param userId 推荐人用户ID
     * @param page 页码，默认1
     * @param pageSize 每页数量，默认20
     * @return 被推荐人列表
     */
    @GetMapping("/referred-users/{userId}")
    public Result<List<ReferredUserDTO>> getReferredUsers(
            @PathVariable Long userId,
            @RequestParam(required = false, defaultValue = "1") Integer page,
            @RequestParam(required = false, defaultValue = "20") Integer pageSize) {
        List<ReferredUserDTO> users = distributionService.getReferredUsers(userId, page, pageSize);
        return Result.success(users);
    }

    // ==================== 提现 ====================

    /**
     * 申请提现
     *
     * @param applyDTO 提现申请信息
     * @return 提现记录信息
     */
    @PostMapping("/withdrawal/apply")
    public Result<WithdrawalVO> applyWithdrawal(@Valid @RequestBody WithdrawalApplyDTO applyDTO) {
        log.info("申请提现请求: userId={}, amount={}", applyDTO.getUserId(), applyDTO.getAmount());
        WithdrawalVO withdrawal = distributionService.applyWithdrawal(applyDTO);
        return Result.success(withdrawal);
    }

    /**
     * 审核提现申请
     *
     * @param auditDTO 审核信息
     * @return 提现记录信息
     */
    @PostMapping("/withdrawal/audit")
    public Result<WithdrawalVO> auditWithdrawal(@Valid @RequestBody WithdrawalAuditDTO auditDTO) {
        log.info("审核提现请求: withdrawalId={}, reviewerId={}, approved={}",
            auditDTO.getWithdrawalId(), auditDTO.getReviewerId(), auditDTO.getApproved());
        WithdrawalVO withdrawal = distributionService.auditWithdrawal(auditDTO);
        return Result.success(withdrawal);
    }

    /**
     * 执行打款
     *
     * @param withdrawalId 提现记录ID
     * @param operatorId 操作者ID
     * @return 提现记录信息
     */
    @PostMapping("/withdrawal/{withdrawalId}/execute")
    public Result<WithdrawalVO> executeWithdrawal(
            @PathVariable Long withdrawalId,
            @RequestParam Long operatorId) {
        log.info("执行打款请求: withdrawalId={}, operatorId={}", withdrawalId, operatorId);
        WithdrawalVO withdrawal = distributionService.executeWithdrawal(withdrawalId, operatorId);
        return Result.success(withdrawal);
    }

    /**
     * 获取用户的提现记录列表
     *
     * @param userId 用户ID
     * @param page 页码，默认1
     * @param pageSize 每页数量，默认20
     * @return 提现记录列表
     */
    @GetMapping("/withdrawals/{userId}")
    public Result<List<WithdrawalVO>> getUserWithdrawals(
            @PathVariable Long userId,
            @RequestParam(required = false, defaultValue = "1") Integer page,
            @RequestParam(required = false, defaultValue = "20") Integer pageSize) {
        List<WithdrawalVO> withdrawals = distributionService.getUserWithdrawals(userId, page, pageSize);
        return Result.success(withdrawals);
    }

    /**
     * 获取待审核的提现申请列表（后台管理）
     *
     * @param page 页码，默认1
     * @param pageSize 每页数量，默认20
     * @return 提现记录列表
     */
    @GetMapping("/withdrawal/pending")
    public Result<List<WithdrawalVO>> getPendingWithdrawals(
            @RequestParam(required = false, defaultValue = "1") Integer page,
            @RequestParam(required = false, defaultValue = "20") Integer pageSize) {
        List<WithdrawalVO> withdrawals = distributionService.getPendingWithdrawals(page, pageSize);
        return Result.success(withdrawals);
    }
}
