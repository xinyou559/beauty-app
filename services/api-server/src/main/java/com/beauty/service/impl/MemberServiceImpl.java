package com.beauty.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.beauty.common.BusinessException;
import com.beauty.dto.*;
import com.beauty.entity.*;
import com.beauty.enums.BalanceType;
import com.beauty.enums.GrowthType;
import com.beauty.mapper.*;
import com.beauty.service.MemberService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 会员服务实现类
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {

    private final MemberMapper memberMapper;
    private final MemberLevelMapper memberLevelMapper;
    private final BalanceLogMapper balanceLogMapper;
    private final GrowthLogMapper growthLogMapper;
    private final UserMapper userMapper;

    /**
     * 获取当前用户的会员信息
     */
    @Override
    public MemberVO getMemberInfo(Long userId) {
        Member member = memberMapper.selectByUserId(userId);
        if (member == null) {
            return null;
        }

        MemberLevel level = memberLevelMapper.selectById(member.getLevelId());
        String levelName = level != null ? level.getLevelName() : null;
        String levelIconUrl = level != null ? level.getIconUrl() : null;

        return MemberVO.fromEntity(member, levelName, levelIconUrl);
    }

    /**
     * 获取会员等级列表
     */
    @Override
    public List<MemberLevelVO> getMemberLevelList() {
        List<MemberLevel> levels = memberLevelMapper.selectAllEnabled();
        return levels.stream()
            .map(MemberLevelVO::fromEntity)
            .collect(Collectors.toList());
    }

    /**
     * 获取用户余额变动日志
     */
    @Override
    public List<BalanceLogVO> getBalanceLogs(Long userId, Integer page, Integer pageSize) {
        page = page != null && page > 0 ? page : 1;
        pageSize = pageSize != null && pageSize > 0 ? pageSize : 20;
        Long offset = (long) (page - 1) * pageSize;

        List<BalanceLog> logs = balanceLogMapper.selectByUserIdWithPage(userId, offset, pageSize);
        return logs.stream()
            .map(BalanceLogVO::fromEntity)
            .collect(Collectors.toList());
    }

    /**
     * 获取用户成长值变动日志
     */
    @Override
    public List<GrowthLogVO> getGrowthLogs(Long userId, Integer page, Integer pageSize) {
        page = page != null && page > 0 ? page : 1;
        pageSize = pageSize != null && pageSize > 0 ? pageSize : 20;
        Long offset = (long) (page - 1) * pageSize;

        List<GrowthLog> logs = growthLogMapper.selectByUserIdWithPage(userId, offset, pageSize);
        return logs.stream()
            .map(GrowthLogVO::fromEntity)
            .collect(Collectors.toList());
    }

    /**
     * 会员充值
     * 充值会增加余额、成长值，并可能触发会员等级升级
     */
    @Override
    @Transactional
    public MemberVO recharge(Long userId, RechargeDTO rechargeDTO) {
        // 获取或创建会员
        Member member = getOrCreateMember(userId);

        // 计算充值金额（元转分）
        Long amountFen = rechargeDTO.getAmount().multiply(new java.math.BigDecimal(100)).longValue();

        // 更新余额
        Long balanceBefore = member.getBalance();
        member.setBalance(member.getBalance() + amountFen);
        member.setTotalRecharge(member.getTotalRecharge() + amountFen);

        // 记录余额变动日志
        BalanceLog balanceLog = new BalanceLog();
        balanceLog.setUserId(userId);
        balanceLog.setMemberId(member.getId());
        balanceLog.setTypeEnum(BalanceType.RECHARGE);
        balanceLog.setAmount(amountFen);
        balanceLog.setBalanceBefore(balanceBefore);
        balanceLog.setBalanceAfter(member.getBalance());
        balanceLog.setBusinessNo("R" + System.currentTimeMillis());
        balanceLog.setDescription("会员充值");
        balanceLogMapper.insert(balanceLog);

        // 增加成长值
        addGrowth(userId, amountFen, GrowthType.RECHARGE.getCode(),
                  balanceLog.getBusinessNo(), "充值增加成长值");

        // 检查是否需要升级会员等级
        checkAndUpgradeLevel(member);

        memberMapper.updateById(member);
        log.info("会员充值成功: userId={}, amount={}", userId, rechargeDTO.getAmount());

        MemberLevel level = memberLevelMapper.selectById(member.getLevelId());
        return MemberVO.fromEntity(member,
            level != null ? level.getLevelName() : null,
            level != null ? level.getIconUrl() : null);
    }

    /**
     * 使用余额支付
     */
    @Override
    @Transactional
    public MemberVO payByBalance(Long userId, Long amount, String businessNo, String description) {
        Member member = memberMapper.selectByUserId(userId);
        if (member == null) {
            throw new BusinessException("用户不是会员，无法使用余额支付");
        }

        if (member.getBalance() < amount) {
            throw new BusinessException("余额不足");
        }

        Long balanceBefore = member.getBalance();
        member.setBalance(member.getBalance() - amount);
        member.setTotalConsume(member.getTotalConsume() + amount);

        // 记录余额变动日志
        BalanceLog balanceLog = new BalanceLog();
        balanceLog.setUserId(userId);
        balanceLog.setMemberId(member.getId());
        balanceLog.setTypeEnum(BalanceType.CONSUME);
        balanceLog.setAmount(-amount); // 扣减用负数
        balanceLog.setBalanceBefore(balanceBefore);
        balanceLog.setBalanceAfter(member.getBalance());
        balanceLog.setBusinessNo(businessNo);
        balanceLog.setDescription(description);
        balanceLogMapper.insert(balanceLog);

        // 增加成长值（消费增加）
        addGrowth(userId, amount, GrowthType.CONSUME.getCode(), businessNo, "消费增加成长值");

        // 检查是否需要升级会员等级
        checkAndUpgradeLevel(member);

        memberMapper.updateById(member);
        log.info("余额支付成功: userId={}, amount={}, businessNo={}", userId, amount, businessNo);

        MemberLevel level = memberLevelMapper.selectById(member.getLevelId());
        return MemberVO.fromEntity(member,
            level != null ? level.getLevelName() : null,
            level != null ? level.getIconUrl() : null);
    }

    /**
     * 余额提现
     */
    @Override
    @Transactional
    public MemberVO withdraw(Long userId, Long amount, String description) {
        Member member = memberMapper.selectByUserId(userId);
        if (member == null) {
            throw new BusinessException("用户不是会员，无法提现");
        }

        if (member.getBalance() < amount) {
            throw new BusinessException("余额不足，无法提现");
        }

        Long balanceBefore = member.getBalance();
        member.setBalance(member.getBalance() - amount);

        // 记录余额变动日志
        BalanceLog balanceLog = new BalanceLog();
        balanceLog.setUserId(userId);
        balanceLog.setMemberId(member.getId());
        balanceLog.setTypeEnum(BalanceType.WITHDRAW);
        balanceLog.setAmount(-amount); // 扣减用负数
        balanceLog.setBalanceBefore(balanceBefore);
        balanceLog.setBalanceAfter(member.getBalance());
        balanceLog.setBusinessNo("W" + System.currentTimeMillis());
        balanceLog.setDescription(description);
        balanceLogMapper.insert(balanceLog);

        memberMapper.updateById(member);
        log.info("余额提现成功: userId={}, amount={}", userId, amount);

        MemberLevel level = memberLevelMapper.selectById(member.getLevelId());
        return MemberVO.fromEntity(member,
            level != null ? level.getLevelName() : null,
            level != null ? level.getIconUrl() : null);
    }

    /**
     * 添加成长值
     */
    @Override
    @Transactional
    public void addGrowth(Long userId, Long amount, Integer type, String businessNo, String description) {
        Member member = getOrCreateMember(userId);

        Long growthBefore = member.getGrowthValue();
        member.setGrowthValue(member.getGrowthValue() + amount);

        // 记录成长值变动日志
        GrowthLog growthLog = new GrowthLog();
        growthLog.setUserId(userId);
        growthLog.setMemberId(member.getId());
        growthLog.setType(type);
        growthLog.setAmount(amount);
        growthLog.setGrowthBefore(growthBefore);
        growthLog.setGrowthAfter(member.getGrowthValue());
        growthLog.setBusinessNo(businessNo);
        growthLog.setDescription(description);
        growthLogMapper.insert(growthLog);

        // 检查是否需要升级会员等级
        checkAndUpgradeLevel(member);

        memberMapper.updateById(member);
        log.info("成长值增加: userId={}, amount={}, type={}", userId, amount, type);
    }

    /**
     * 获取或创建会员
     */
    private Member getOrCreateMember(Long userId) {
        Member member = memberMapper.selectByUserId(userId);
        if (member == null) {
            // 创建新会员，默认等级为最低等级
            MemberLevel lowestLevel = memberLevelMapper.selectLowestLevel();

            member = new Member();
            member.setUserId(userId);
            member.setLevelId(lowestLevel != null ? lowestLevel.getId() : null);
            member.setBalance(0L);
            member.setTotalRecharge(0L);
            member.setTotalConsume(0L);
            member.setGrowthValue(0L);
            member.setMemberTime(LocalDateTime.now());
            member.setLevelUpgradeTime(LocalDateTime.now());
            memberMapper.insert(member);
            log.info("创建新会员: userId={}, levelId={}", userId, member.getLevelId());
        }
        return member;
    }

    /**
     * 检查并升级会员等级
     */
    private void checkAndUpgradeLevel(Member member) {
        List<MemberLevel> levels = memberLevelMapper.selectAllEnabled();
        if (levels.isEmpty()) {
            return;
        }

        MemberLevel currentLevel = memberLevelMapper.selectById(member.getLevelId());
        Long currentTotalRecharge = member.getTotalRecharge();
        Long currentTotalConsume = member.getTotalConsume();
        Long currentGrowth = member.getGrowthValue();

        // 按等级排序从低到高遍历，找到第一个满足条件的等级
        for (MemberLevel level : levels) {
            boolean rechargeSatisfied = level.getRechargeThreshold() == null ||
                currentTotalRecharge >= level.getRechargeThreshold();
            boolean consumeSatisfied = level.getConsumeThreshold() == null ||
                currentTotalConsume >= level.getConsumeThreshold();

            // 如果满足充值或消费门槛，且等级比当前高，则升级
            if ((rechargeSatisfied || consumeSatisfied) && level.getLevelSort() < currentLevel.getLevelSort()) {
                member.setLevelId(level.getId());
                member.setLevelUpgradeTime(LocalDateTime.now());
                log.info("会员升级: userId={}, oldLevel={}, newLevel={}",
                    member.getUserId(),
                    currentLevel != null ? currentLevel.getLevelName() : "无",
                    level.getLevelName());
                break;
            }
        }
    }
}
