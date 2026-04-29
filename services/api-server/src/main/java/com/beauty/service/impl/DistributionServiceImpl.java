package com.beauty.service.impl;

import com.beauty.common.BusinessException;
import com.beauty.dto.*;
import com.beauty.entity.*;
import com.beauty.enums.*;
import com.beauty.mapper.*;
import com.beauty.service.DistributionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 分销服务实现类
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DistributionServiceImpl implements DistributionService {

    private final DistributionRelationMapper relationMapper;
    private final CommissionRecordMapper commissionMapper;
    private final WithdrawalMapper withdrawalMapper;
    private final UserMapper userMapper;

    /**
     * 绑定分销关系
     */
    @Override
    @Transactional
    public DistributionRelationVO bindRelation(Long userId, String referralCode, String source) {
        // 查询推荐码对应的分销关系
        DistributionRelation existRelation = relationMapper.selectByReferralCode(referralCode);
        if (existRelation == null) {
            throw new BusinessException("推荐码无效");
        }

        // 不能自己推荐自己
        if (existRelation.getReferrerId().equals(userId)) {
            throw new BusinessException("不能推荐自己");
        }

        // 检查用户是否已经有推荐人
        DistributionRelation userRelation = relationMapper.selectByReferredId(userId);
        if (userRelation != null) {
            throw new BusinessException("您已经有推荐人了");
        }

        // 创建分销关系
        DistributionRelation relation = new DistributionRelation();
        relation.setReferrerId(existRelation.getReferrerId());
        relation.setReferredId(userId);
        relation.setReferralCode(referralCode);
        relation.setSource(source);
        relation.setBindTime(LocalDateTime.now());
        relation.setCommissionCalculated(false);
        relationMapper.insert(relation);

        // 更新用户的referrer_id
        User user = userMapper.selectById(userId);
        if (user != null) {
            user.setReferrerId(existRelation.getReferrerId());
            userMapper.updateById(user);
        }

        log.info("分销关系绑定成功: userId={}, referrerId={}, code={}", userId, existRelation.getReferrerId(), referralCode);
        return DistributionRelationVO.fromEntity(relation);
    }

    /**
     * 获取用户的分销关系
     */
    @Override
    public DistributionRelationVO getRelationByUserId(Long userId) {
        DistributionRelation relation = relationMapper.selectByReferredId(userId);
        return DistributionRelationVO.fromEntity(relation);
    }

    /**
     * 获取用户的推荐人信息
     */
    @Override
    public UserVO getReferrer(Long userId) {
        DistributionRelation relation = relationMapper.selectByReferredId(userId);
        if (relation == null) {
            return null;
        }
        User referrer = userMapper.selectById(relation.getReferrerId());
        return UserVO.fromEntity(referrer);
    }

    /**
     * 获取用户的推荐码
     */
    @Override
    public String getReferralCode(Long userId) {
        // 为用户生成一个唯一的推荐码（使用用户ID的十六进制）
        return "R" + Long.toHexString(userId).toUpperCase();
    }

    /**
     * 计算订单佣金
     */
    @Override
    @Transactional
    public CommissionRecordVO calculateCommission(Long orderId, Long orderAmount) {
        // 检查是否已计算过佣金
        CommissionRecord existRecord = commissionMapper.selectByOrderId(orderId);
        if (existRecord != null) {
            throw new BusinessException("该订单已计算过佣金");
        }

        // 查询订单的分销关系
        Order order = new Order(); // TODO: 从订单服务获取
        order.setUserId(0L); // 简化

        DistributionRelation relation = relationMapper.selectByReferredId(order.getUserId());
        if (relation == null || relation.getReferrerId() == null) {
            log.info("该用户没有推荐人，不计算佣金: userId={}", order.getUserId());
            return null;
        }

        // 计算佣金（假设佣金比例为5%）
        Long commissionAmount = (long)(orderAmount * 0.05);

        // 创建佣金记录
        CommissionRecord record = new CommissionRecord();
        record.setReferrerId(relation.getReferrerId());
        record.setReferredId(relation.getReferredId());
        record.setOrderId(orderId);
        record.setOrderNo(order.getOrderNo());
        record.setRelationId(relation.getId());
        record.setAmount(commissionAmount);
        record.setStatusEnum(CommissionStatus.PENDING);
        commissionMapper.insert(record);

        // 更新分销关系的首单
        if (!relation.getCommissionCalculated()) {
            relation.setFirstOrderId(orderId);
            relation.setCommissionCalculated(true);
            relationMapper.updateById(relation);
        }

        log.info("佣金计算成功: orderId={}, referrerId={}, amount={}", orderId, relation.getReferrerId(), commissionAmount);
        return CommissionRecordVO.fromEntity(record);
    }

    /**
     * 获取用户的佣金记录列表
     */
    @Override
    public List<CommissionRecordVO> getUserCommissions(Long userId, Integer page, Integer pageSize) {
        page = page != null && page > 0 ? page : 1;
        pageSize = pageSize != null && pageSize > 0 ? pageSize : 20;
        Long offset = (long) (page - 1) * pageSize;

        List<CommissionRecord> records = commissionMapper.selectByReferrerIdWithPage(userId, offset, pageSize);
        return records.stream()
            .map(CommissionRecordVO::fromEntity)
            .collect(Collectors.toList());
    }

    /**
     * 获取用户的佣金汇总
     */
    @Override
    public CommissionSummaryDTO getCommissionSummary(Long userId) {
        CommissionSummaryDTO summary = new CommissionSummaryDTO();

        // 累计佣金
        Long total = commissionMapper.sumAmountByReferrerIdAndStatus(userId, null);
        summary.setTotalCommission(total != null ?
            new BigDecimal(total).divide(new BigDecimal(100)) : BigDecimal.ZERO);

        // 已释放佣金
        Long released = commissionMapper.sumAmountByReferrerIdAndStatus(userId, CommissionStatus.RELEASED.getCode());
        summary.setReleasedCommission(released != null ?
            new BigDecimal(released).divide(new BigDecimal(100)) : BigDecimal.ZERO);

        // 待释放佣金
        Long pending = commissionMapper.sumAmountByReferrerIdAndStatus(userId, CommissionStatus.PENDING.getCode());
        summary.setPendingCommission(pending != null ?
            new BigDecimal(pending).divide(new BigDecimal(100)) : BigDecimal.ZERO);

        // 已提现佣金
        Long withdrawn = commissionMapper.sumAmountByReferrerIdAndStatus(userId, CommissionStatus.WITHDRAWN.getCode());
        summary.setWithdrawnCommission(withdrawn != null ?
            new BigDecimal(withdrawn).divide(new BigDecimal(100)) : BigDecimal.ZERO);

        // 可提现佣金 = 已释放 - 已提现
        BigDecimal withdrawable = summary.getReleasedCommission().subtract(summary.getWithdrawnCommission());
        summary.setWithdrawableCommission(withdrawable);

        return summary;
    }

    /**
     * 获取被推荐人列表
     */
    @Override
    public List<ReferredUserDTO> getReferredUsers(Long userId, Integer page, Integer pageSize) {
        // TODO: 实现获取被推荐人及其消费记录的逻辑
        return new ArrayList<>();
    }

    /**
     * 申请提现
     */
    @Override
    @Transactional
    public WithdrawalVO applyWithdrawal(WithdrawalApplyDTO applyDTO) {
        // 检查可提现佣金是否足够
        CommissionSummaryDTO summary = getCommissionSummary(applyDTO.getUserId());
        if (summary.getWithdrawableCommission().compareTo(
                new BigDecimal(applyDTO.getAmount()).divide(new BigDecimal(100))) < 0) {
            throw new BusinessException("可提现佣金不足");
        }

        // 检查是否有待处理的提现申请
        List<Withdrawal> pendingWithdrawals = withdrawalMapper.selectByUserIdWithPage(
            applyDTO.getUserId(), 0L, 10);
        for (Withdrawal w : pendingWithdrawals) {
            if (w.getStatus().equals(WithdrawalStatus.PENDING.getCode()) ||
                w.getStatus().equals(WithdrawalStatus.APPROVED.getCode()) ||
                w.getStatus().equals(WithdrawalStatus.PAYING.getCode())) {
                throw new BusinessException("您有待处理的提现申请，请等待处理完成后再申请");
            }
        }

        // 计算手续费（假设2%）
        Long amount = applyDTO.getAmount();
        Long fee = (long)(amount * 0.02);
        Long actualAmount = amount - fee;

        // 创建提现记录
        Withdrawal withdrawal = new Withdrawal();
        withdrawal.setWithdrawalNo("WD" + System.currentTimeMillis());
        withdrawal.setUserId(applyDTO.getUserId());
        withdrawal.setAmount(amount);
        withdrawal.setFee(fee);
        withdrawal.setActualAmount(actualAmount);
        withdrawal.setStatusEnum(WithdrawalStatus.PENDING);
        withdrawal.setUserRemark(applyDTO.getUserRemark());
        withdrawalMapper.insert(withdrawal);

        log.info("提现申请成功: withdrawalId={}, userId={}, amount={}", withdrawal.getId(), applyDTO.getUserId(), amount);
        return WithdrawalVO.fromEntity(withdrawal);
    }

    /**
     * 审核提现申请
     */
    @Override
    @Transactional
    public WithdrawalVO auditWithdrawal(WithdrawalAuditDTO auditDTO) {
        Withdrawal withdrawal = withdrawalMapper.selectById(auditDTO.getWithdrawalId());
        if (withdrawal == null) {
            throw new BusinessException("提现记录不存在");
        }

        if (!withdrawal.getStatus().equals(WithdrawalStatus.PENDING.getCode())) {
            throw new BusinessException("此提现申请不是待处理状态");
        }

        withdrawal.setReviewerId(auditDTO.getReviewerId());
        withdrawal.setReviewTime(LocalDateTime.now());
        withdrawal.setReviewRemark(auditDTO.getReviewRemark());

        if (auditDTO.getApproved()) {
            withdrawal.setStatusEnum(WithdrawalStatus.APPROVED);
            log.info("提现审核通过: withdrawalId={}, reviewerId={}", withdrawal.getId(), auditDTO.getReviewerId());
        } else {
            withdrawal.setStatusEnum(WithdrawalStatus.REJECTED);
            log.info("提现审核拒绝: withdrawalId={}, reviewerId={}, reason={}",
                withdrawal.getId(), auditDTO.getReviewerId(), auditDTO.getReviewRemark());
        }

        withdrawalMapper.updateById(withdrawal);
        return WithdrawalVO.fromEntity(withdrawal);
    }

    /**
     * 执行打款
     */
    @Override
    @Transactional
    public WithdrawalVO executeWithdrawal(Long withdrawalId, Long operatorId) {
        Withdrawal withdrawal = withdrawalMapper.selectById(withdrawalId);
        if (withdrawal == null) {
            throw new BusinessException("提现记录不存在");
        }

        if (!withdrawal.getStatus().equals(WithdrawalStatus.APPROVED.getCode())) {
            throw new BusinessException("此提现申请未通过审核");
        }

        // TODO: 调用微信企业付款到零钱接口
        String payNo = "PAY" + System.currentTimeMillis();

        withdrawal.setStatusEnum(WithdrawalStatus.PAYING);
        withdrawal.setPayTime(LocalDateTime.now());
        withdrawal.setPayNo(payNo);
        withdrawalMapper.updateById(withdrawal);

        // 更新相关佣金记录的状态
        // TODO: 将对应的佣金记录状态更新为已提现

        // 更新状态为已完成
        withdrawal.setStatusEnum(WithdrawalStatus.COMPLETED);
        withdrawalMapper.updateById(withdrawal);

        log.info("提现打款成功: withdrawalId={}, payNo={}", withdrawalId, payNo);
        return WithdrawalVO.fromEntity(withdrawal);
    }

    /**
     * 获取用户的提现记录列表
     */
    @Override
    public List<WithdrawalVO> getUserWithdrawals(Long userId, Integer page, Integer pageSize) {
        page = page != null && page > 0 ? page : 1;
        pageSize = pageSize != null && pageSize > 0 ? pageSize : 20;
        Long offset = (long) (page - 1) * pageSize;

        List<Withdrawal> withdrawals = withdrawalMapper.selectByUserIdWithPage(userId, offset, pageSize);
        return withdrawals.stream()
            .map(WithdrawalVO::fromEntity)
            .collect(Collectors.toList());
    }

    /**
     * 获取待审核的提现申请列表
     */
    @Override
    public List<WithdrawalVO> getPendingWithdrawals(Integer page, Integer pageSize) {
        page = page != null && page > 0 ? page : 1;
        pageSize = pageSize != null && pageSize > 0 ? pageSize : 20;
        Long offset = (long) (page - 1) * pageSize;

        List<Withdrawal> withdrawals = withdrawalMapper.selectByStatusWithPage(
            WithdrawalStatus.PENDING.getCode(), offset, pageSize);
        return withdrawals.stream()
            .map(WithdrawalVO::fromEntity)
            .collect(Collectors.toList());
    }
}
