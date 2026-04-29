package com.beauty.service;

import com.beauty.dto.*;

import java.util.List;

/**
 * 分销服务接口
 * 定义分销相关的业务操作
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
public interface DistributionService {

    // ==================== 分销关系 ====================

    /**
     * 绑定分销关系（通过推荐码）
     *
     * @param userId 被推荐人用户ID
     * @param referralCode 推荐码
     * @param source 来源
     * @return 分销关系视图对象
     */
    DistributionRelationVO bindRelation(Long userId, String referralCode, String source);

    /**
     * 获取用户的分销关系
     *
     * @param userId 用户ID
     * @return 分销关系视图对象
     */
    DistributionRelationVO getRelationByUserId(Long userId);

    /**
     * 获取用户的推荐人信息
     *
     * @param userId 用户ID
     * @return 推荐人信息
     */
    UserVO getReferrer(Long userId);

    /**
     * 获取用户的推荐码
     *
     * @param userId 用户ID
     * @return 推荐码
     */
    String getReferralCode(Long userId);

    // ==================== 佣金 ====================

    /**
     * 计算订单佣金（订单核销后调用）
     *
     * @param orderId 订单ID
     * @param orderAmount 订单金额（分）
     * @return 佣金记录视图对象
     */
    CommissionRecordVO calculateCommission(Long orderId, Long orderAmount);

    /**
     * 获取用户的佣金记录列表
     *
     * @param userId 用户ID（推荐人）
     * @param page 页码
     * @param pageSize 每页数量
     * @return 佣金记录列表
     */
    List<CommissionRecordVO> getUserCommissions(Long userId, Integer page, Integer pageSize);

    /**
     * 获取用户的累计佣金和可提现佣金
     *
     * @param userId 用户ID
     * @return 佣金汇总信息
     */
    CommissionSummaryDTO getCommissionSummary(Long userId);

    /**
     * 获取被推荐人的消费记录
     *
     * @param userId 推荐人用户ID
     * @param page 页码
     * @param pageSize 每页数量
     * @return 被推荐人及其消费记录
     */
    List<ReferredUserDTO> getReferredUsers(Long userId, Integer page, Integer pageSize);

    // ==================== 提现 ====================

    /**
     * 申请提现
     *
     * @param applyDTO 提现申请信息
     * @return 提现记录视图对象
     */
    WithdrawalVO applyWithdrawal(WithdrawalApplyDTO applyDTO);

    /**
     * 审核提现申请
     *
     * @param auditDTO 审核信息
     * @return 提现记录视图对象
     */
    WithdrawalVO auditWithdrawal(WithdrawalAuditDTO auditDTO);

    /**
     * 执行打款
     *
     * @param withdrawalId 提现记录ID
     * @param operatorId 操作者ID
     * @return 提现记录视图对象
     */
    WithdrawalVO executeWithdrawal(Long withdrawalId, Long operatorId);

    /**
     * 获取用户的提现记录列表
     *
     * @param userId 用户ID
     * @param page 页码
     * @param pageSize 每页数量
     * @return 提现记录列表
     */
    List<WithdrawalVO> getUserWithdrawals(Long userId, Integer page, Integer pageSize);

    /**
     * 获取待审核的提现申请列表
     *
     * @param page 页码
     * @param pageSize 每页数量
     * @return 提现记录列表
     */
    List<WithdrawalVO> getPendingWithdrawals(Integer page, Integer pageSize);
}
