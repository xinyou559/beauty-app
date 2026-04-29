package com.beauty.controller;

import com.beauty.common.Result;
import com.beauty.dto.*;
import com.beauty.service.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 会员控制器
 * 处理会员相关的API请求
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Slf4j
@RestController
@RequestMapping("/member")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    /**
     * 获取当前用户的会员信息
     *
     * @param userId 用户ID
     * @return 会员信息
     */
    @GetMapping("/info/{userId}")
    public Result<MemberVO> getMemberInfo(@PathVariable Long userId) {
        MemberVO memberVO = memberService.getMemberInfo(userId);
        return Result.success(memberVO);
    }

    /**
     * 获取会员等级列表
     *
     * @return 会员等级列表
     */
    @GetMapping("/levels")
    public Result<List<MemberLevelVO>> getMemberLevelList() {
        List<MemberLevelVO> levels = memberService.getMemberLevelList();
        return Result.success(levels);
    }

    /**
     * 获取余额变动日志
     *
     * @param userId 用户ID
     * @param page 页码，默认1
     * @param pageSize 每页数量，默认20
     * @return 余额变动日志列表
     */
    @GetMapping("/{userId}/balance-logs")
    public Result<List<BalanceLogVO>> getBalanceLogs(
            @PathVariable Long userId,
            @RequestParam(required = false, defaultValue = "1") Integer page,
            @RequestParam(required = false, defaultValue = "20") Integer pageSize) {
        List<BalanceLogVO> logs = memberService.getBalanceLogs(userId, page, pageSize);
        return Result.success(logs);
    }

    /**
     * 获取成长值变动日志
     *
     * @param userId 用户ID
     * @param page 页码，默认1
     * @param pageSize 每页数量，默认20
     * @return 成长值变动日志列表
     */
    @GetMapping("/{userId}/growth-logs")
    public Result<List<GrowthLogVO>> getGrowthLogs(
            @PathVariable Long userId,
            @RequestParam(required = false, defaultValue = "1") Integer page,
            @RequestParam(required = false, defaultValue = "20") Integer pageSize) {
        List<GrowthLogVO> logs = memberService.getGrowthLogs(userId, page, pageSize);
        return Result.success(logs);
    }

    // ==================== Phase 11 会员增强接口 ====================

    /**
     * 会员充值
     *
     * @param userId 用户ID
     * @param rechargeDTO 充值信息
     * @return 充值后的会员信息
     */
    @PostMapping("/{userId}/recharge")
    public Result<MemberVO> recharge(
            @PathVariable Long userId,
            @Valid @RequestBody RechargeDTO rechargeDTO) {
        log.info("会员充值请求: userId={}, amount={}", userId, rechargeDTO.getAmount());
        MemberVO memberVO = memberService.recharge(userId, rechargeDTO);
        return Result.success(memberVO);
    }

    /**
     * 使用余额支付（下单时调用）
     *
     * @param userId 用户ID
     * @param amount 支付金额（分）
     * @param businessNo 业务单号（订单号）
     * @param description 描述
     * @return 支付后的会员信息
     */
    @PostMapping("/{userId}/pay-by-balance")
    public Result<MemberVO> payByBalance(
            @PathVariable Long userId,
            @RequestParam Long amount,
            @RequestParam String businessNo,
            @RequestParam(required = false, defaultValue = "余额支付") String description) {
        log.info("余额支付请求: userId={}, amount={}, businessNo={}", userId, amount, businessNo);
        MemberVO memberVO = memberService.payByBalance(userId, amount, businessNo, description);
        return Result.success(memberVO);
    }

    /**
     * 余额提现
     *
     * @param userId 用户ID
     * @param amount 提现金额（分）
     * @param description 描述
     * @return 提现后的会员信息
     */
    @PostMapping("/{userId}/withdraw")
    public Result<MemberVO> withdraw(
            @PathVariable Long userId,
            @RequestParam Long amount,
            @RequestParam(required = false, defaultValue = "余额提现") String description) {
        log.info("余额提现请求: userId={}, amount={}", userId, amount);
        MemberVO memberVO = memberService.withdraw(userId, amount, description);
        return Result.success(memberVO);
    }
}
