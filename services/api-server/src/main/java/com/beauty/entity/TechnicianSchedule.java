package com.beauty.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 技师班次实体类
 *
 * @author 后端开发团队
 * @version 1.0.0
 * <p>
 * 表名：t_technician_schedule
 * 说明：存储技师班次配置信息
 * </p>
 */
@Data
@TableName("t_technician_schedule")
public class TechnicianSchedule implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 班次ID
     */
    @TableId(value = "schedule_id", type = IdType.ASSIGN_ID)
    private String scheduleId;

    /**
     * 技师ID
     */
    @TableField("technician_id")
    private String technicianId;

    /**
     * 班次类型：REGULAR-固定班次，TEMPORARY-临时调整
     */
    @TableField("schedule_type")
    private String scheduleType;

    /**
     * 开始日期
     */
    @TableField("start_date")
    private LocalDate startDate;

    /**
     * 结束日期（临时班次时使用）
     */
    @TableField("end_date")
    private LocalDate endDate;

    /**
     * 可用时段：0-上午，1-下午，2-晚上（JSON数组存储）
     */
    @TableField("slots")
    private String slots;

    /**
     * 创建时间
     */
    @TableField(value = "created_at", fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    /**
     * 更新时间
     */
    @TableField(value = "updated_at", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;

    /**
     * 逻辑删除标记：0-未删除，1-已删除
     */
    @TableLogic
    @TableField("deleted")
    private Integer deleted;
}
