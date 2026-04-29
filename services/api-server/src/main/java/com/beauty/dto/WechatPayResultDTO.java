package com.beauty.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 微信支付预下单结果DTO
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class WechatPayResultDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 预支付交易会话标识（用于调起支付）
     */
    private String prepayId;

    /**
     * 支付签名
     */
    private String paySign;

    /**
     * 时间戳
     */
    private String timeStamp;

    /**
     * 随机字符串
     */
    private String nonceStr;

    /**
     * 订单ID
     */
    private Long orderId;
}
