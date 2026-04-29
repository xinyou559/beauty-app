package com.beauty.controller;

import com.beauty.common.Result;
import com.beauty.dto.*;
import com.beauty.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 订单控制器
 * 处理订单相关的API请求
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Slf4j
@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // ==================== Phase 6 订单创建 + 微信支付 ====================

    /**
     * 创建订单
     *
     * @param createDTO 创建订单信息
     * @return 订单信息
     */
    @PostMapping("/create")
    public Result<OrderVO> createOrder(@Valid @RequestBody OrderCreateDTO createDTO) {
        log.info("创建订单请求: userId={}, productId={}, technicianId={}",
            createDTO.getUserId(), createDTO.getProductId(), createDTO.getTechnicianId());
        OrderVO orderVO = orderService.createOrder(createDTO);
        return Result.success(orderVO);
    }

    /**
     * 获取订单详情
     *
     * @param orderId 订单ID
     * @return 订单信息
     */
    @GetMapping("/{orderId}")
    public Result<OrderVO> getOrderById(@PathVariable Long orderId) {
        OrderVO orderVO = orderService.getOrderById(orderId);
        return Result.success(orderVO);
    }

    /**
     * 获取订单详情（根据订单编号）
     *
     * @param orderNo 订单编号
     * @return 订单信息
     */
    @GetMapping("/no/{orderNo}")
    public Result<OrderVO> getOrderByOrderNo(@PathVariable String orderNo) {
        OrderVO orderVO = orderService.getOrderByOrderNo(orderNo);
        return Result.success(orderVO);
    }

    /**
     * 获取用户的订单列表
     *
     * @param userId 用户ID
     * @param status 订单状态筛选（可选）
     * @param page 页码，默认1
     * @param pageSize 每页数量，默认20
     * @return 订单列表
     */
    @GetMapping("/user/{userId}")
    public Result<List<OrderVO>> getUserOrders(
            @PathVariable Long userId,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false, defaultValue = "1") Integer page,
            @RequestParam(required = false, defaultValue = "20") Integer pageSize) {
        List<OrderVO> orders = orderService.getUserOrders(userId, status, page, pageSize);
        return Result.success(orders);
    }

    /**
     * 微信支付预下单
     *
     * @param requestDTO 支付请求信息
     * @return 预下单结果
     */
    @PostMapping("/wechat-pay/pre-order")
    public Result<WechatPayResultDTO> wechatPayPreOrder(@Valid @RequestBody WechatPayRequestDTO requestDTO) {
        log.info("微信支付预下单请求: orderId={}, amount={}", requestDTO.getOrderId(), requestDTO.getAmount());
        WechatPayResultDTO result = orderService.wechatPayPreOrder(requestDTO);
        return Result.success(result);
    }

    /**
     * 微信支付回调通知
     *
     * @param notifyData 回调数据
     * @return 处理结果
     */
    @PostMapping("/wechat-pay/notify")
    public Result<String> wechatPayNotify(@RequestBody String notifyData) {
        log.info("收到微信支付回调通知");
        Boolean success = orderService.wechatPayNotify(notifyData);
        return success ? Result.success("SUCCESS") : Result.businessError("处理失败");
    }

    /**
     * 取消订单
     *
     * @param orderId 订单ID
     * @param userId 用户ID
     */
    @PostMapping("/{orderId}/cancel")
    public Result<Void> cancelOrder(@PathVariable Long orderId, @RequestParam Long userId) {
        log.info("取消订单请求: orderId={}, userId={}", orderId, userId);
        orderService.cancelOrder(orderId, userId);
        return Result.success();
    }

    // ==================== Phase 7 订单分配 + 确认 + 核销 ====================

    /**
     * 分配订单给商户
     *
     * @param orderId 订单ID
     * @param merchantId 商户ID
     * @param adminId 管理员ID
     * @return 订单信息
     */
    @PostMapping("/{orderId}/allocate")
    public Result<OrderVO> allocateOrder(
            @PathVariable Long orderId,
            @RequestParam Long merchantId,
            @RequestParam Long adminId) {
        log.info("分配订单请求: orderId={}, merchantId={}, adminId={}", orderId, merchantId, adminId);
        OrderVO orderVO = orderService.allocateOrder(orderId, merchantId, adminId);
        return Result.success(orderVO);
    }

    /**
     * 技师确认接单
     *
     * @param orderId 订单ID
     * @param technicianId 技师ID
     * @return 订单信息
     */
    @PostMapping("/{orderId}/confirm")
    public Result<OrderVO> confirmOrder(
            @PathVariable Long orderId,
            @RequestParam Long technicianId) {
        log.info("技师确认接单请求: orderId={}, technicianId={}", orderId, technicianId);
        OrderVO orderVO = orderService.confirmOrder(orderId, technicianId);
        return Result.success(orderVO);
    }

    /**
     * 核销订单（扫码核销）
     *
     * @param verifyCode 核销码（订单ID或订单编号）
     * @param operatorId 操作者ID
     * @param operatorType 操作者类型：TECHNICIAN-技师，ADMIN-管理员
     * @return 订单信息
     */
    @PostMapping("/complete")
    public Result<OrderVO> completeOrder(
            @RequestParam String verifyCode,
            @RequestParam Long operatorId,
            @RequestParam(defaultValue = "TECHNICIAN") String operatorType) {
        log.info("核销订单请求: verifyCode={}, operatorId={}, operatorType={}", verifyCode, operatorId, operatorType);
        OrderVO orderVO = orderService.completeOrder(verifyCode, operatorId, operatorType);
        return Result.success(orderVO);
    }

    /**
     * 获取商户的订单列表
     *
     * @param merchantId 商户ID
     * @param status 订单状态筛选（可选）
     * @param page 页码，默认1
     * @param pageSize 每页数量，默认20
     * @return 订单列表
     */
    @GetMapping("/merchant/{merchantId}")
    public Result<List<OrderVO>> getMerchantOrders(
            @PathVariable Long merchantId,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false, defaultValue = "1") Integer page,
            @RequestParam(required = false, defaultValue = "20") Integer pageSize) {
        List<OrderVO> orders = orderService.getMerchantOrders(merchantId, status, page, pageSize);
        return Result.success(orders);
    }

    /**
     * 检查技师时段是否可用
     *
     * @param technicianId 技师ID
     * @param appointmentDate 预约日期
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param excludeOrderId 排除的订单ID（可选）
     * @return 是否可用
     */
    @GetMapping("/check-availability")
    public Result<Boolean> checkTechnicianAvailable(
            @RequestParam Long technicianId,
            @RequestParam String appointmentDate,
            @RequestParam String startTime,
            @RequestParam String endTime,
            @RequestParam(required = false) Long excludeOrderId) {
        Boolean available = orderService.checkTechnicianAvailable(
            technicianId, appointmentDate, startTime, endTime, excludeOrderId);
        return Result.success(available);
    }
}
