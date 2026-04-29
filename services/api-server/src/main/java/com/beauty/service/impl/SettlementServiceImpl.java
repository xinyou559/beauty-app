package com.beauty.service.impl;

import com.beauty.common.BusinessException;
import com.beauty.dto.*;
import com.beauty.entity.*;
import com.beauty.enums.OrderStatus;
import com.beauty.enums.SettlementStatus;
import com.beauty.mapper.*;
import com.beauty.service.SettlementService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 结算服务实现类
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SettlementServiceImpl implements SettlementService {

    private final SettlementMapper settlementMapper;
    private final MerchantSettlementMapper merchantSettlementMapper;
    private final OrderMapper orderMapper;

    /**
     * 生成结算单
     */
    @Override
    @Transactional
    public List<SettlementVO> generateSettlements(Long merchantId, Integer settleDay, Long operatorId) {
        // TODO: 从配置服务获取结算天数配置
        if (settleDay == null) {
            settleDay = 7; // 默认T+7
        }

        // 计算结算截止时间：当前时间往前推N天
        LocalDateTime beforeDate = LocalDateTime.now().minusDays(settleDay);

        // 查询已过结算周期但未结算的订单
        List<Long> unsettledOrderIds = settlementMapper.selectUnsettledOrderIds(merchantId, settleDay, beforeDate);

        if (unsettledOrderIds.isEmpty()) {
            log.info("没有需要结算的订单: merchantId={}, settleDay={}", merchantId, settleDay);
            return new ArrayList<>();
        }

        // 按商户分组
        // TODO: 实际实现中需要按商户分组处理结算单
        // 这里简化处理，生成一个结算单包含所有订单

        // 生成结算单编号
        String settlementNo = "SET" + System.currentTimeMillis();

        // TODO: 获取商户信息
        Settlement settlement = new Settlement();
        settlement.setSettlementNo(settlementNo);
        settlement.setMerchantId(merchantId != null ? merchantId : 0L);
        settlement.setMerchantName("商户"); // TODO: 获取实际商户名称
        settlement.setPeriodStartDate(beforeDate.minusDays(settleDay));
        settlement.setPeriodEndDate(beforeDate);
        settlement.setOrderCount(unsettledOrderIds.size());

        // 计算金额（简化处理）
        Long totalAmount = 0L;
        Long totalCommission = 0L;
        Long totalDistribution = 0L;

        List<MerchantSettlement> items = new ArrayList<>();
        for (Long orderId : unsettledOrderIds) {
            Order order = orderMapper.selectById(orderId);
            if (order != null) {
                Long orderAmount = order.getPayAmount();
                // 假设平台抽佣20%，分销预留5%
                Long platformCommission = (long)(orderAmount * 0.20);
                Long distributionReserve = (long)(orderAmount * 0.05);
                Long merchantAmount = orderAmount - platformCommission - distributionReserve;

                totalAmount += orderAmount;
                totalCommission += platformCommission;
                totalDistribution += distributionReserve;

                MerchantSettlement item = new MerchantSettlement();
                item.setSettlementNo(settlementNo);
                item.setOrderId(orderId);
                item.setOrderNo(order.getOrderNo());
                item.setMerchantId(order.getMerchantId());
                item.setOrderCompleteTime(order.getCompleteTime());
                item.setOrderAmount(orderAmount);
                item.setPlatformRate(20);
                item.setPlatformCommission(platformCommission);
                item.setDistributionReserve(distributionReserve);
                item.setMerchantAmount(merchantAmount);
                items.add(item);
            }
        }

        settlement.setTotalAmount(totalAmount);
        settlement.setPlatformCommission(totalCommission);
        settlement.setDistributionReserve(totalDistribution);
        settlement.setSettleAmount(totalAmount - totalCommission - totalDistribution);
        settlement.setStatusEnum(SettlementStatus.PENDING);

        settlementMapper.insert(settlement);

        // 保存明细
        for (MerchantSettlement item : items) {
            item.setSettlementId(settlement.getId());
            merchantSettlementMapper.insert(item);
        }

        log.info("生成结算单成功: settlementNo={}, orderCount={}, settleAmount={}",
            settlementNo, settlement.getOrderCount(), settlement.getSettleAmount());

        List<SettlementVO> result = new ArrayList<>();
        SettlementVO vo = SettlementVO.fromEntity(settlement);
        result.add(vo);
        return result;
    }

    /**
     * 获取结算单详情
     */
    @Override
    public SettlementVO getSettlementById(Long settlementId) {
        Settlement settlement = settlementMapper.selectById(settlementId);
        if (settlement == null) {
            throw new BusinessException("结算单不存在");
        }
        return buildSettlementVO(settlement);
    }

    /**
     * 获取结算单详情（根据结算单编号）
     */
    @Override
    public SettlementVO getSettlementBySettlementNo(String settlementNo) {
        Settlement settlement = settlementMapper.selectBySettlementNo(settlementNo);
        if (settlement == null) {
            throw new BusinessException("结算单不存在");
        }
        return buildSettlementVO(settlement);
    }

    /**
     * 获取商户的结算单列表
     */
    @Override
    public List<SettlementVO> getMerchantSettlements(Long merchantId, Integer page, Integer pageSize) {
        page = page != null && page > 0 ? page : 1;
        pageSize = pageSize != null && pageSize > 0 ? pageSize : 20;
        Long offset = (long) (page - 1) * pageSize;

        List<Settlement> settlements = settlementMapper.selectByMerchantIdWithPage(merchantId, offset, pageSize);
        return settlements.stream()
            .map(SettlementVO::fromEntity)
            .collect(Collectors.toList());
    }

    /**
     * 获取待结算的结算单列表
     */
    @Override
    public List<SettlementVO> getPendingSettlements(Integer page, Integer pageSize) {
        page = page != null && page > 0 ? page : 1;
        pageSize = pageSize != null && pageSize > 0 ? pageSize : 20;
        Long offset = (long) (page - 1) * pageSize;

        List<Settlement> settlements = settlementMapper.selectByStatusWithPage(
            SettlementStatus.PENDING.getCode(), offset, pageSize);
        return settlements.stream()
            .map(SettlementVO::fromEntity)
            .collect(Collectors.toList());
    }

    /**
     * 确认结算
     */
    @Override
    @Transactional
    public SettlementVO confirmSettlement(Long settlementId, Long operatorId, String remark) {
        Settlement settlement = settlementMapper.selectById(settlementId);
        if (settlement == null) {
            throw new BusinessException("结算单不存在");
        }

        if (!settlement.getStatus().equals(SettlementStatus.PENDING.getCode())) {
            throw new BusinessException("此结算单不是待结算状态");
        }

        settlement.setStatusEnum(SettlementStatus.SETTLED);
        settlement.setSettleDate(LocalDateTime.now());
        if (remark != null) {
            settlement.setRemark(remark);
        }
        settlementMapper.updateById(settlement);

        log.info("确认结算: settlementId={}, operatorId={}", settlementId, operatorId);
        return SettlementVO.fromEntity(settlement);
    }

    /**
     * 取消结算单
     */
    @Override
    @Transactional
    public SettlementVO cancelSettlement(Long settlementId, Long operatorId, String reason) {
        Settlement settlement = settlementMapper.selectById(settlementId);
        if (settlement == null) {
            throw new BusinessException("结算单不存在");
        }

        if (!settlement.getStatus().equals(SettlementStatus.PENDING.getCode())) {
            throw new BusinessException("此结算单不是待结算状态");
        }

        settlement.setStatusEnum(SettlementStatus.CANCELLED);
        settlement.setRemark(reason);
        settlementMapper.updateById(settlement);

        log.info("取消结算单: settlementId={}, operatorId={}, reason={}", settlementId, operatorId, reason);
        return SettlementVO.fromEntity(settlement);
    }

    /**
     * 构建结算单视图对象（包含明细）
     */
    private SettlementVO buildSettlementVO(Settlement settlement) {
        SettlementVO vo = SettlementVO.fromEntity(settlement);

        // 查询明细
        List<MerchantSettlement> items = merchantSettlementMapper.selectBySettlementId(settlement.getId());
        vo.setItems(items.stream()
            .map(MerchantSettlementVO::fromEntity)
            .collect(Collectors.toList()));

        return vo;
    }
}
