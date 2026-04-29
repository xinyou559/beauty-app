package com.beauty.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 用户登录请求DTO
 * 用于微信授权登录
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class UserLoginDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 微信授权code
     */
    private String code;

    /**
     * 微信用户信息（可选）
     */
    private String encryptedData;

    /**
     * 微信解密算法的向量
     */
    private String iv;

    /**
     * 推荐人ID（可选）
     */
    private Long referrerId;
}
