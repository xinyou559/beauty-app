package com.beauty.dto;

import lombok.Data;

/**
 * 可用时段响应DTO
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class AvailableSlotResponse {

    /**
     * 时段：0-上午，1-下午，2-晚上
     */
    private Integer slot;

    /**
     * 是否可用
     */
    private Boolean available;

    /**
     * 不可用原因
     */
    private String reason;
}
