package com.beauty.dto;

import lombok.Data;

/**
 * 技师更新请求DTO
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class TechnicianUpdateRequest {

    /**
     * 技师姓名
     */
    private String name;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 头像URL
     */
    private String avatar;

    /**
     * 职称/头衔
     */
    private String title;

    /**
     * 个人简介
     */
    private String introduction;
}
