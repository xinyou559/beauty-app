package com.beauty.service;

import com.beauty.dto.UserLoginDTO;
import com.beauty.dto.UserVO;

/**
 * 用户服务接口
 * 定义用户相关的业务操作
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
public interface UserService {

    /**
     * 微信授权登录
     * 如果用户不存在则自动创建
     *
     * @param loginDTO 登录信息
     * @return 用户视图对象
     */
    UserVO wxLogin(UserLoginDTO loginDTO);

    /**
     * 根据用户ID查询用户信息
     *
     * @param userId 用户ID
     * @return 用户视图对象
     */
    UserVO getUserById(Long userId);

    /**
     * 根据OpenID查询用户信息
     *
     * @param openId 微信OpenID
     * @return 用户视图对象
     */
    UserVO getUserByOpenId(String openId);

    /**
     * 更新用户信息
     *
     * @param userId 用户ID
     * @param nickname 昵称
     * @param avatarUrl 头像URL
     * @return 用户视图对象
     */
    UserVO updateUserInfo(Long userId, String nickname, String avatarUrl);

    /**
     * 绑定手机号
     *
     * @param userId 用户ID
     * @param phone 手机号
     * @return 用户视图对象
     */
    UserVO bindPhone(Long userId, String phone);

    /**
     * 获取推荐用户数量
     *
     * @param userId 推荐人用户ID
     * @return 推荐用户数量
     */
    Long getReferralCount(Long userId);
}
