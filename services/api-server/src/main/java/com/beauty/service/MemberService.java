package com.beauty.service;

import com.beauty.dto.*;

import java.util.List;

/**
 * 会员服务接口
 * 定义会员相关的业务操作
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
public interface MemberService {

    /**
     * 获取当前用户的会员信息
     *
     * @param userId 用户ID
     * @return 会员视图对象
     */
    MemberVO getMemberInfo(Long userId);

    /**
     * 获取会员等级列表
     *
     * @return 会员等级列表
     */
    List<MemberLevelVO> getMemberLevelList();

    /**
     * 获取用户余额变动日志
     *
     * @param userId 用户ID
     * @param page 页码
     * @param pageSize 每页数量
     * @return 余额变动日志列表
     */
    List<BalanceLogVO> getBalanceLogs(Long userId, Integer page, Integer pageSize);

    /**
     * 获取用户成长值变动日志
     *
     * @param userId 用户ID
     * @param page 页码
     * @param pageSize 每页数量
     * @return 成长值变动日志列表
     */
    List<GrowthLogVO> getGrowthLogs(Long userId, Integer page, Integer pageSize);

    /**
     * 会员充值
     *
     * @param userId 用户ID
     * @param rechargeDTO 充值信息
     * @return 充值结果
     */
    MemberVO recharge(Long userId, RechargeDTO rechargeDTO);

    /**
     * 使用余额支付
     *
     * @param userId 用户ID
     * @param amount 支付金额（分）
     * @param businessNo 业务单号
     * @param description 描述
     * @return 支付后的会员信息
     */
    MemberVO payByBalance(Long userId, Long amount, String businessNo, String description);

    /**
     * 余额提现
     *
     * @param userId 用户ID
     * @param amount 提现金额（分）
     * @param description 描述
     * @return 提现后的会员信息
     */
    MemberVO withdraw(Long userId, Long amount, String description);

    /**
     * 添加成长值
     *
     * @param userId 用户ID
     * @param amount 成长值
     * @param type 变动类型
     * @param businessNo 业务单号
     * @param description 描述
     */
    void addGrowth(Long userId, Long amount, Integer type, String businessNo, String description);
}
