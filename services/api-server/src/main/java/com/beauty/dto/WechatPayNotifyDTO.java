package com.beauty.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 微信支付回调通知DTO
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class WechatPayNotifyDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 微信支付交易号
     */
    private String transactionId;

    /**
     * 商户订单号
     */
    private String orderNo;

    /**
     * 交易状态：SUCCESS-支付成功，REFUND-转入退款，NOTPAY-未支付，CLOSED-已关闭
     */
    private String tradeState;

    /**
     * 交易类型：JSAPI-公众号支付，NATIVE-扫码支付，APP-APP支付
     */
    private String tradeType;

    /**
     * 用户支付金额（分）
     */
    private Long totalAmount;

    /**
     * 现金支付金额（分）
     */
    private Long cashAmount;

    /**
     * 支付时间
     */
    private String payTime;

    /**
     * 商家数据包
     */
    private String attach;

    /**
     * 支付完成时间
     */
    private String successTime;
}
