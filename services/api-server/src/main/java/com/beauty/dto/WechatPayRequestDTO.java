package com.beauty.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 微信支付预下单请求DTO
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class WechatPayRequestDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 订单ID
     */
    private Long orderId;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 订单金额（分）
     */
    private Long amount;

    /**
     * 商品描述
     */
    private String description;

    /**
     * 用户的openid
     */
    private String openId;
}
