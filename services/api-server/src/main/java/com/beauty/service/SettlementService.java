package com.beauty.service;

import com.beauty.dto.*;

import java.util.List;

/**
 * 结算服务接口
 * 定义T+N结算相关的业务操作
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
public interface SettlementService {

    /**
     * 生成结算单（系统自动或手动触发）
     *
     * @param merchantId 商户ID（可选，为空表示生成所有商户的结算单）
     * @param settleDay 结算天数（T+N）
     * @param operatorId 操作者ID
     * @return 生成的结算单列表
     */
    List<SettlementVO> generateSettlements(Long merchantId, Integer settleDay, Long operatorId);

    /**
     * 获取结算单详情
     *
     * @param settlementId 结算单ID
     * @return 结算单信息
     */
    SettlementVO getSettlementById(Long settlementId);

    /**
     * 获取结算单详情（根据结算单编号）
     *
     * @param settlementNo 结算单编号
     * @return 结算单信息
     */
    SettlementVO getSettlementBySettlementNo(String settlementNo);

    /**
     * 获取商户的结算单列表
     *
     * @param merchantId 商户ID
     * @param page 页码
     * @param pageSize 每页数量
     * @return 结算单列表
     */
    List<SettlementVO> getMerchantSettlements(Long merchantId, Integer page, Integer pageSize);

    /**
     * 获取待结算的结算单列表
     *
     * @param page 页码
     * @param pageSize 每页数量
     * @return 结算单列表
     */
    List<SettlementVO> getPendingSettlements(Integer page, Integer pageSize);

    /**
     * 确认结算（标记为已结算）
     *
     * @param settlementId 结算单ID
     * @param operatorId 操作者ID
     * @param remark 备注
     * @return 结算单信息
     */
    SettlementVO confirmSettlement(Long settlementId, Long operatorId, String remark);

    /**
     * 取消结算单
     *
     * @param settlementId 结算单ID
     * @param operatorId 操作者ID
     * @param reason 取消原因
     * @return 结算单信息
     */
    SettlementVO cancelSettlement(Long settlementId, Long operatorId, String reason);
}
