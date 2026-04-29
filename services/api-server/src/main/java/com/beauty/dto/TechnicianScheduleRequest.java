package com.beauty.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

/**
 * 技师班次配置请求DTO
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class TechnicianScheduleRequest {

    /**
     * 班次类型：REGULAR-固定班次，TEMPORARY-临时调整
     */
    @NotBlank(message = "班次类型不能为空")
    private String scheduleType;

    /**
     * 开始日期（yyyy-MM-dd）
     */
    @NotBlank(message = "开始日期不能为空")
    private String startDate;

    /**
     * 结束日期（yyyy-MM-dd），临时班次时必填
     */
    private String endDate;

    /**
     * 可用时段：[0, 1, 2] 表示上午/下午/晚上
     */
    @NotEmpty(message = "可用时段不能为空")
    private List<Integer> slots;
}
