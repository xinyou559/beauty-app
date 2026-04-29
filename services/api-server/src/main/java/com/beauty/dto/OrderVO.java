package com.beauty.dto;

import com.beauty.entity.Order;
import com.beauty.enums.OrderStatus;
import com.beauty.enums.PayMethod;
import com.beauty.enums.PayStatus;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 订单视图对象
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class OrderVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 订单ID
     */
    private Long id;

    /**
     * 订单编号
     */
    private String orderNo;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 服务项目ID
     */
    private Long productId;

    /**
     * 服务名称
     */
    private String productName;

    /**
     * 技师ID
     */
    private Long technicianId;

    /**
     * 技师名称
     */
    private String technicianName;

    /**
     * 商户ID
     */
    private Long merchantId;

    /**
     * 商户名称
     */
    private String merchantName;

    /**
     * 预约日期
     */
    private LocalDateTime appointmentDate;

    /**
     * 预约开始时间
     */
    private String startTime;

    /**
     * 预约结束时间
     */
    private String endTime;

    /**
     * 订单总金额（元）
     */
    private BigDecimal totalAmount;

    /**
     * 优惠金额（元）
     */
    private BigDecimal discountAmount;

    /**
     * 实付金额（元）
     */
    private BigDecimal payAmount;

    /**
     * 余额支付金额（元）
     */
    private BigDecimal balancePayAmount;

    /**
     * 微信支付金额（元）
     */
    private BigDecimal wechatPayAmount;

    /**
     * 支付方式
     */
    private Integer payMethod;

    /**
     * 支付方式描述
     */
    private String payMethodDesc;

    /**
     * 支付状态
     */
    private Integer payStatus;

    /**
     * 支付状态描述
     */
    private String payStatusDesc;

    /**
     * 订单状态
     */
    private Integer status;

    /**
     * 订单状态描述
     */
    private String statusDesc;

    /**
     * 核销二维码内容
     */
    private String verifyCode;

    /**
     * 支付时间
     */
    private LocalDateTime payTime;

    /**
     * 完成时间
     */
    private LocalDateTime completeTime;

    /**
     * 用户备注
     */
    private String userRemark;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 从实体转换到视图对象
     *
     * @param order 订单实体
     * @return 订单视图对象
     */
    public static OrderVO fromEntity(Order order) {
        if (order == null) {
            return null;
        }
        OrderVO vo = new OrderVO();
        vo.setId(order.getId());
        vo.setOrderNo(order.getOrderNo());
        vo.setUserId(order.getUserId());
        vo.setProductId(order.getProductId());
        vo.setProductName(order.getProductName());
        vo.setTechnicianId(order.getTechnicianId());
        vo.setTechnicianName(order.getTechnicianName());
        vo.setMerchantId(order.getMerchantId());
        vo.setMerchantName(order.getMerchantName());
        vo.setAppointmentDate(order.getAppointmentDate());
        vo.setStartTime(order.getStartTime());
        vo.setEndTime(order.getEndTime());
        vo.setTotalAmount(order.getTotalAmount() != null ?
            new BigDecimal(order.getTotalAmount()).divide(new BigDecimal(100)) : null);
        vo.setDiscountAmount(order.getDiscountAmount() != null ?
            new BigDecimal(order.getDiscountAmount()).divide(new BigDecimal(100)) : null);
        vo.setPayAmount(order.getPayAmount() != null ?
            new BigDecimal(order.getPayAmount()).divide(new BigDecimal(100)) : null);
        vo.setBalancePayAmount(order.getBalancePayAmount() != null ?
            new BigDecimal(order.getBalancePayAmount()).divide(new BigDecimal(100)) : null);
        vo.setWechatPayAmount(order.getWechatPayAmount() != null ?
            new BigDecimal(order.getWechatPayAmount()).divide(new BigDecimal(100)) : null);
        vo.setPayMethod(order.getPayMethod());
        vo.setPayMethodDesc(order.getPayMethodEnum() != null ? order.getPayMethodEnum().getDescription() : null);
        vo.setPayStatus(order.getPayStatus());
        vo.setPayStatusDesc(order.getPayStatusEnum() != null ? order.getPayStatusEnum().getDescription() : null);
        vo.setStatus(order.getStatus());
        vo.setStatusDesc(order.getStatusEnum() != null ? order.getStatusEnum().getDescription() : null);
        vo.setVerifyCode(order.getVerifyCode());
        vo.setPayTime(order.getPayTime());
        vo.setCompleteTime(order.getCompleteTime());
        vo.setUserRemark(order.getUserRemark());
        vo.setCreateTime(order.getCreateTime());
        return vo;
    }
}
