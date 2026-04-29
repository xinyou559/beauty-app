package com.beauty.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 订单事件日志实体类
 * 记录订单状态变更的每一个事件，用于追溯订单变更历史
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
@TableName("order_event")
public class OrderEvent implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 事件唯一标识ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 关联的订单ID
     */
    private Long orderId;

    /**
     * 事件类型：CREATE-创建，PAY-支付，ALLOCATE-分配，CONFIRM-确认，COMPLETE-完成，CANCEL-取消，REFUND-退款
     */
    private String eventType;

    /**
     * 变更前状态
     */
    private Integer fromStatus;

    /**
     * 变更后状态
     */
    private Integer toStatus;

    /**
     * 操作用户ID
     */
    private Long operatorId;

    /**
     * 操作者类型：USER-用户，ADMIN-后台管理员，SYSTEM-系统
     */
    private String operatorType;

    /**
     * 事件描述
     */
    private String description;

    /**
     * 扩展数据（JSON格式）
     */
    private String extraData;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 逻辑删除标记：0-未删除，1-已删除
     */
    @TableLogic
    private Integer deleted;
}
