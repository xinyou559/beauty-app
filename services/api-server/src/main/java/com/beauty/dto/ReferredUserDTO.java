package com.beauty.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * 被推荐人信息DTO
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class ReferredUserDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 被推荐人用户ID
     */
    private Long userId;

    /**
     * 被推荐人昵称
     */
    private String nickname;

    /**
     * 被推荐人头像
     */
    private String avatarUrl;

    /**
     * 注册时间
     */
    private String registerTime;

    /**
     * 累计订单数
     */
    private Integer totalOrders;

    /**
     * 累计消费金额（元）
     */
    private BigDecimal totalConsume;

    /**
     * 给推荐人带来的累计佣金（元）
     */
    private BigDecimal totalCommission;

    /**
     * 订单列表
     */
    private List<CommissionRecordVO> orders;
}
