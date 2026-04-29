package com.beauty.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.beauty.common.BusinessException;
import com.beauty.dto.*;
import com.beauty.entity.*;
import com.beauty.enums.*;
import com.beauty.mapper.*;
import com.beauty.service.MemberService;
import com.beauty.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * 订单服务实现类
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderMapper orderMapper;
    private final OrderEventMapper orderEventMapper;
    private final MemberService memberService;

    /**
     * 创建订单
     */
    @Override
    @Transactional
    public OrderVO createOrder(OrderCreateDTO createDTO) {
        // TODO: 获取服务项目和技师的详细信息
        // 这里简化处理，假设产品ID和技师ID都存在

        // 生成订单编号
        String orderNo = generateOrderNo();

        // 创建订单
        Order order = new Order();
        order.setOrderNo(orderNo);
        order.setUserId(createDTO.getUserId());
        order.setProductId(createDTO.getProductId());
        order.setProductName("服务项目"); // TODO: 从产品服务获取
        order.setTechnicianId(createDTO.getTechnicianId());
        order.setTechnicianName("技师"); // TODO: 从技师服务获取
        order.setAppointmentDate(LocalDateTime.parse(createDTO.getAppointmentDate() + " " + createDTO.getStartTime(),
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
        order.setStartTime(createDTO.getStartTime());
        order.setEndTime(createDTO.getEndTime());
        order.setUserRemark(createDTO.getUserRemark());

        // TODO: 获取实际价格
        order.setTotalAmount(10000L); // 默认100元
        order.setDiscountAmount(0L);
        order.setPayAmount(10000L);

        order.setStatus(OrderStatus.PENDING_PAYMENT.getCode());
        order.setPayStatus(PayStatus.UNPAID.getCode());

        // 生成核销码
        order.setVerifyCode(generateVerifyCode(order.getId()));

        orderMapper.insert(order);

        // 记录订单事件
        recordOrderEvent(order.getId(), null, OrderStatus.PENDING_PAYMENT.getCode(),
            "USER", String.valueOf(createDTO.getUserId()), "订单创建");

        log.info("订单创建成功: orderId={}, orderNo={}", order.getId(), orderNo);
        return OrderVO.fromEntity(order);
    }

    /**
     * 获取订单详情
     */
    @Override
    public OrderVO getOrderById(Long orderId) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            throw new BusinessException("订单不存在");
        }
        return OrderVO.fromEntity(order);
    }

    /**
     * 获取订单详情（根据订单编号）
     */
    @Override
    public OrderVO getOrderByOrderNo(String orderNo) {
        Order order = orderMapper.selectByOrderNo(orderNo);
        if (order == null) {
            throw new BusinessException("订单不存在");
        }
        return OrderVO.fromEntity(order);
    }

    /**
     * 获取用户的订单列表
     */
    @Override
    public List<OrderVO> getUserOrders(Long userId, Integer status, Integer page, Integer pageSize) {
        page = page != null && page > 0 ? page : 1;
        pageSize = pageSize != null && pageSize > 0 ? pageSize : 20;
        Long offset = (long) (page - 1) * pageSize;

        List<Order> orders;
        if (status != null) {
            orders = orderMapper.selectByUserIdAndStatusWithPage(userId, status, offset, pageSize);
        } else {
            orders = orderMapper.selectByUserIdWithPage(userId, offset, pageSize);
        }

        return orders.stream()
            .map(OrderVO::fromEntity)
            .collect(Collectors.toList());
    }

    /**
     * 微信支付预下单
     */
    @Override
    public WechatPayResultDTO wechatPayPreOrder(WechatPayRequestDTO requestDTO) {
        // TODO: 实际项目中需要调用微信支付统一下单接口
        // 这里简化处理，返回模拟数据
        Order order = orderMapper.selectById(requestDTO.getOrderId());
        if (order == null) {
            throw new BusinessException("订单不存在");
        }

        if (!order.getStatus().equals(OrderStatus.PENDING_PAYMENT.getCode())) {
            throw new BusinessException("订单状态不是待支付");
        }

        WechatPayResultDTO result = new WechatPayResultDTO();
        result.setOrderId(order.getId());
        result.setPrepayId("prepay_" + UUID.randomUUID().toString().replace("-", ""));
        result.setTimeStamp(String.valueOf(System.currentTimeMillis() / 1000));
        result.setNonceStr(UUID.randomUUID().toString());
        result.setPaySign("mock_pay_sign"); // TODO: 实际签名

        log.info("微信支付预下单成功: orderId={}, prepayId={}", order.getId(), result.getPrepayId());
        return result;
    }

    /**
     * 微信支付回调通知处理
     */
    @Override
    @Transactional
    public Boolean wechatPayNotify(String notifyData) {
        // TODO: 实际项目中需要解析微信支付回调数据并验证签名
        // 这里简化处理，假设处理成功

        // 模拟解析订单号
        String orderNo = "ORD" + System.currentTimeMillis();

        Order order = orderMapper.selectByOrderNo(orderNo);
        if (order == null) {
            log.warn("微信支付回调订单不存在: orderNo={}", orderNo);
            return false;
        }

        // 更新订单状态
        Integer fromStatus = order.getStatus();
        order.setStatus(OrderStatus.PAID.getCode());
        order.setPayStatus(PayStatus.PAID.getCode());
        order.setPayTime(LocalDateTime.now());
        order.setPayMethodEnum(PayMethod.WECHAT);
        order.setWechatPayAmount(order.getPayAmount());
        orderMapper.updateById(order);

        // 生成核销码
        order.setVerifyCode(generateVerifyCode(order.getId()));
        orderMapper.updateById(order);

        // 记录订单事件
        recordOrderEvent(order.getId(), fromStatus, OrderStatus.PAID.getCode(),
            "SYSTEM", null, "微信支付成功");

        log.info("微信支付回调处理成功: orderId={}", order.getId());
        return true;
    }

    /**
     * 取消订单
     */
    @Override
    @Transactional
    public void cancelOrder(Long orderId, Long userId) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            throw new BusinessException("订单不存在");
        }

        if (!order.getUserId().equals(userId)) {
            throw new BusinessException("无权取消此订单");
        }

        if (!order.getStatus().equals(OrderStatus.PENDING_PAYMENT.getCode())) {
            throw new BusinessException("只有待支付的订单才能取消");
        }

        Integer fromStatus = order.getStatus();
        order.setStatus(OrderStatus.CANCELLED.getCode());
        order.setCancelTime(LocalDateTime.now());
        orderMapper.updateById(order);

        // 记录订单事件
        recordOrderEvent(order.getId(), fromStatus, OrderStatus.CANCELLED.getCode(),
            "USER", String.valueOf(userId), "用户取消订单");

        log.info("订单取消成功: orderId={}, userId={}", orderId, userId);
    }

    /**
     * 分配订单给商户
     */
    @Override
    @Transactional
    public OrderVO allocateOrder(Long orderId, Long merchantId, Long adminId) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            throw new BusinessException("订单不存在");
        }

        if (!order.getStatus().equals(OrderStatus.PAID.getCode())) {
            throw new BusinessException("只有已支付的订单才能分配");
        }

        // TODO: 获取商户信息
        Integer fromStatus = order.getStatus();
        order.setMerchantId(merchantId);
        order.setMerchantName("商户"); // TODO: 从商户服务获取
        order.setStatus(OrderStatus.ASSIGNED.getCode());
        orderMapper.updateById(order);

        // 记录订单事件
        recordOrderEvent(order.getId(), fromStatus, OrderStatus.ASSIGNED.getCode(),
            "ADMIN", String.valueOf(adminId), "订单分配给商户");

        log.info("订单分配成功: orderId={}, merchantId={}", orderId, merchantId);
        return OrderVO.fromEntity(order);
    }

    /**
     * 技师确认接单
     */
    @Override
    @Transactional
    public OrderVO confirmOrder(Long orderId, Long technicianId) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            throw new BusinessException("订单不存在");
        }

        if (!order.getStatus().equals(OrderStatus.ASSIGNED.getCode())) {
            throw new BusinessException("只有已分配的订单才能确认");
        }

        if (!order.getTechnicianId().equals(technicianId)) {
            throw new BusinessException("此订单不属于该技师");
        }

        Integer fromStatus = order.getStatus();
        order.setStatus(OrderStatus.CONFIRMED.getCode());
        orderMapper.updateById(order);

        // 记录订单事件
        recordOrderEvent(order.getId(), fromStatus, OrderStatus.CONFIRMED.getCode(),
            "TECHNICIAN", String.valueOf(technicianId), "技师确认接单");

        log.info("技师确认接单成功: orderId={}, technicianId={}", orderId, technicianId);
        return OrderVO.fromEntity(order);
    }

    /**
     * 核销订单
     */
    @Override
    @Transactional
    public OrderVO completeOrder(String verifyCode, Long operatorId, String operatorType) {
        Order order = orderMapper.selectById(verifyCode);
        if (order == null) {
            // 也尝试通过orderNo查找
            order = orderMapper.selectByOrderNo(verifyCode);
        }

        if (order == null) {
            throw new BusinessException("订单不存在");
        }

        if (!order.getStatus().equals(OrderStatus.CONFIRMED.getCode())) {
            throw new BusinessException("只有已确认的订单才能核销");
        }

        Integer fromStatus = order.getStatus();
        order.setStatus(OrderStatus.COMPLETED.getCode());
        order.setCompleteTime(LocalDateTime.now());
        orderMapper.updateById(order);

        // 记录订单事件
        recordOrderEvent(order.getId(), fromStatus, OrderStatus.COMPLETED.getCode(),
            operatorType, String.valueOf(operatorId), "订单核销完成");

        log.info("订单核销成功: orderId={}, operatorId={}, operatorType={}", order.getId(), operatorId, operatorType);
        return OrderVO.fromEntity(order);
    }

    /**
     * 获取商户的订单列表
     */
    @Override
    public List<OrderVO> getMerchantOrders(Long merchantId, Integer status, Integer page, Integer pageSize) {
        page = page != null && page > 0 ? page : 1;
        pageSize = pageSize != null && pageSize > 0 ? pageSize : 20;
        Long offset = (long) (page - 1) * pageSize;

        List<Order> orders;
        if (status != null) {
            orders = orderMapper.selectByMerchantIdAndStatusWithPage(merchantId, status, offset, pageSize);
        } else {
            orders = orderMapper.selectByMerchantIdWithPage(merchantId, offset, pageSize);
        }

        return orders.stream()
            .map(OrderVO::fromEntity)
            .collect(Collectors.toList());
    }

    /**
     * 检查技师时段是否可用
     */
    @Override
    public Boolean checkTechnicianAvailable(Long technicianId, String appointmentDate,
                                            String startTime, String endTime, Long excludeOrderId) {
        LocalDateTime date = LocalDateTime.parse(appointmentDate + " 00:00",
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

        Long conflictCount = orderMapper.countConflictOrders(technicianId, date, startTime, endTime, excludeOrderId);
        return conflictCount == 0;
    }

    /**
     * 生成订单编号
     */
    private String generateOrderNo() {
        return "ORD" + System.currentTimeMillis() + String.format("%04d", (int)(Math.random() * 10000));
    }

    /**
     * 生成核销码
     */
    private String generateVerifyCode(Long orderId) {
        // 使用订单ID的十六进制作为核销码，便于扫码查询
        return Long.toHexString(orderId).toUpperCase();
    }

    /**
     * 记录订单事件
     */
    private void recordOrderEvent(Long orderId, Integer fromStatus, Integer toStatus,
                                  String operatorType, String operatorId, String description) {
        OrderEvent event = new OrderEvent();
        event.setOrderId(orderId);
        event.setEventType(getEventType(fromStatus, toStatus));
        event.setFromStatus(fromStatus);
        event.setToStatus(toStatus);
        event.setOperatorType(operatorType);
        event.setOperatorId(operatorId != null ? Long.parseLong(operatorId) : null);
        event.setDescription(description);
        orderEventMapper.insert(event);
    }

    /**
     * 根据状态变更获取事件类型
     */
    private String getEventType(Integer fromStatus, Integer toStatus) {
        if (toStatus == null) {
            return "CREATE";
        }
        OrderStatus toStatusEnum = OrderStatus.getByCode(toStatus);
        if (toStatusEnum == null) {
            return "UPDATE";
        }
        return switch (toStatusEnum) {
            case PENDING_PAYMENT -> "CREATE";
            case PAID -> "PAY";
            case ASSIGNED -> "ALLOCATE";
            case CONFIRMED -> "CONFIRM";
            case COMPLETED -> "COMPLETE";
            case REFUNDED -> "REFUND";
            case CANCELLED -> "CANCEL";
        };
    }
}
