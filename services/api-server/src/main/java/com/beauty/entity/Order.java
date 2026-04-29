package com.beauty.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.beauty.enums.OrderStatus;
import com.beauty.enums.PayMethod;
import com.beauty.enums.PayStatus;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 订单实体类
 * 代表用户的预约订单，包含订单金额、状态、支付信息等
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
@TableName("orders")
public class Order implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 订单唯一标识ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 订单编号（展示给用户的订单号）
     */
    private String orderNo;

    /**
     * 关联的用户ID
     */
    private Long userId;

    /**
     * 关联的服务项目ID
     */
    private Long productId;

    /**
     * 服务名称（冗余存储，便于查询）
     */
    private String productName;

    /**
     * 关联的技师ID
     */
    private Long technicianId;

    /**
     * 技师名称（冗余存储）
     */
    private String technicianName;

    /**
     * 分配的商户ID（订单分配后填充）
     */
    private Long merchantId;

    /**
     * 商户名称（冗余存储）
     */
    private String merchantName;

    /**
     * 预约日期
     */
    private LocalDateTime appointmentDate;

    /**
     * 预约开始时段（格式：HH:mm）
     */
    private String startTime;

    /**
     * 预约结束时段（格式：HH:mm）
     */
    private String endTime;

    /**
     * 订单总金额（单位：分）
     */
    private Long totalAmount;

    /**
     * 优惠金额（单位：分）
     */
    private Long discountAmount;

    /**
     * 实付金额（单位：分）
     */
    private Long payAmount;

    /**
     * 余额支付金额（单位：分）
     */
    private Long balancePayAmount;

    /**
     * 微信支付金额（单位：分）
     */
    private Long wechatPayAmount;

    /**
     * 支付方式
     * @see PayMethod
     */
    private Integer payMethod;

    /**
     * 支付状态
     * @see PayStatus
     */
    private Integer payStatus;

    /**
     * 订单状态
     * @see OrderStatus
     */
    private Integer status;

    /**
     * 订单二维码内容（包含订单ID，用于核销）
     */
    private String verifyCode;

    /**
     * 支付时间
     */
    private LocalDateTime payTime;

    /**
     * 完成时间（核销时间）
     */
    private LocalDateTime completeTime;

    /**
     * 取消时间
     */
    private LocalDateTime cancelTime;

    /**
     * 退款时间
     */
    private LocalDateTime refundTime;

    /**
     * 用户备注
     */
    private String userRemark;

    /**
     * 后台备注
     */
    private String adminRemark;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 逻辑删除标记：0-未删除，1-已删除
     */
    @TableLogic
    private Integer deleted;

    /**
     * 获取订单状态枚举
     *
     * @return 订单状态枚举
     */
    public OrderStatus getStatusEnum() {
        return OrderStatus.getByCode(this.status);
    }

    /**
     * 设置订单状态枚举
     *
     * @param status 状态枚举
     */
    public void setStatusEnum(OrderStatus status) {
        this.status = status != null ? status.getCode() : null;
    }

    /**
     * 获取支付状态枚举
     *
     * @return 支付状态枚举
     */
    public PayStatus getPayStatusEnum() {
        return PayStatus.getByCode(this.payStatus);
    }

    /**
     * 设置支付状态枚举
     *
     * @param payStatus 支付状态枚举
     */
    public void setPayStatusEnum(PayStatus payStatus) {
        this.payStatus = payStatus != null ? payStatus.getCode() : null;
    }

    /**
     * 获取支付方式枚举
     *
     * @return 支付方式枚举
     */
    public PayMethod getPayMethodEnum() {
        return PayMethod.getByCode(this.payMethod);
    }

    /**
     * 设置支付方式枚举
     *
     * @param payMethod 支付方式枚举
     */
    public void setPayMethodEnum(PayMethod payMethod) {
        this.payMethod = payMethod != null ? payMethod.getCode() : null;
    }
}
