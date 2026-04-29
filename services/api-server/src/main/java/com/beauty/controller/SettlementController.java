package com.beauty.controller;

import com.beauty.common.Result;
import com.beauty.dto.SettlementVO;
import com.beauty.service.SettlementService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 结算控制器
 * 处理结算相关的API请求
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Slf4j
@RestController
@RequestMapping("/settlement")
@RequiredArgsConstructor
public class SettlementController {

    private final SettlementService settlementService;

    /**
     * 生成结算单
     *
     * @param merchantId 商户ID（可选）
     * @param settleDay 结算天数
     * @param operatorId 操作者ID
     * @return 生成的结算单列表
     */
    @PostMapping("/generate")
    public Result<List<SettlementVO>> generateSettlements(
            @RequestParam(required = false) Long merchantId,
            @RequestParam(required = false, defaultValue = "7") Integer settleDay,
            @RequestParam Long operatorId) {
        log.info("生成结算单请求: merchantId={}, settleDay={}, operatorId={}", merchantId, settleDay, operatorId);
        List<SettlementVO> settlements = settlementService.generateSettlements(merchantId, settleDay, operatorId);
        return Result.success(settlements);
    }

    /**
     * 获取结算单详情
     *
     * @param settlementId 结算单ID
     * @return 结算单信息
     */
    @GetMapping("/{settlementId}")
    public Result<SettlementVO> getSettlementById(@PathVariable Long settlementId) {
        SettlementVO settlement = settlementService.getSettlementById(settlementId);
        return Result.success(settlement);
    }

    /**
     * 获取结算单详情（根据结算单编号）
     *
     * @param settlementNo 结算单编号
     * @return 结算单信息
     */
    @GetMapping("/no/{settlementNo}")
    public Result<SettlementVO> getSettlementBySettlementNo(@PathVariable String settlementNo) {
        SettlementVO settlement = settlementService.getSettlementBySettlementNo(settlementNo);
        return Result.success(settlement);
    }

    /**
     * 获取商户的结算单列表
     *
     * @param merchantId 商户ID
     * @param page 页码，默认1
     * @param pageSize 每页数量，默认20
     * @return 结算单列表
     */
    @GetMapping("/merchant/{merchantId}")
    public Result<List<SettlementVO>> getMerchantSettlements(
            @PathVariable Long merchantId,
            @RequestParam(required = false, defaultValue = "1") Integer page,
            @RequestParam(required = false, defaultValue = "20") Integer pageSize) {
        List<SettlementVO> settlements = settlementService.getMerchantSettlements(merchantId, page, pageSize);
        return Result.success(settlements);
    }

    /**
     * 获取待结算的结算单列表
     *
     * @param page 页码，默认1
     * @param pageSize 每页数量，默认20
     * @return 结算单列表
     */
    @GetMapping("/pending")
    public Result<List<SettlementVO>> getPendingSettlements(
            @RequestParam(required = false, defaultValue = "1") Integer page,
            @RequestParam(required = false, defaultValue = "20") Integer pageSize) {
        List<SettlementVO> settlements = settlementService.getPendingSettlements(page, pageSize);
        return Result.success(settlements);
    }

    /**
     * 确认结算
     *
     * @param settlementId 结算单ID
     * @param operatorId 操作者ID
     * @param remark 备注
     * @return 结算单信息
     */
    @PostMapping("/{settlementId}/confirm")
    public Result<SettlementVO> confirmSettlement(
            @PathVariable Long settlementId,
            @RequestParam Long operatorId,
            @RequestParam(required = false) String remark) {
        log.info("确认结算请求: settlementId={}, operatorId={}", settlementId, operatorId);
        SettlementVO settlement = settlementService.confirmSettlement(settlementId, operatorId, remark);
        return Result.success(settlement);
    }

    /**
     * 取消结算单
     *
     * @param settlementId 结算单ID
     * @param operatorId 操作者ID
     * @param reason 取消原因
     * @return 结算单信息
     */
    @PostMapping("/{settlementId}/cancel")
    public Result<SettlementVO> cancelSettlement(
            @PathVariable Long settlementId,
            @RequestParam Long operatorId,
            @RequestParam String reason) {
        log.info("取消结算单请求: settlementId={}, operatorId={}, reason={}", settlementId, operatorId, reason);
        SettlementVO settlement = settlementService.cancelSettlement(settlementId, operatorId, reason);
        return Result.success(settlement);
    }
}
