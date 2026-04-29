package com.beauty.controller;

import com.beauty.common.Result;
import com.beauty.dto.UserLoginDTO;
import com.beauty.dto.UserVO;
import com.beauty.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * 用户控制器
 * 处理用户相关的API请求
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Slf4j
@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /**
     * 微信授权登录
     *
     * @param loginDTO 登录信息
     * @return 用户信息
     */
    @PostMapping("/wx-login")
    public Result<UserVO> wxLogin(@Valid @RequestBody UserLoginDTO loginDTO) {
        log.info("微信登录请求: code={}", loginDTO.getCode());
        UserVO userVO = userService.wxLogin(loginDTO);
        return Result.success(userVO);
    }

    /**
     * 获取当前用户信息
     *
     * @param userId 用户ID
     * @return 用户信息
     */
    @GetMapping("/info/{userId}")
    public Result<UserVO> getUserInfo(@PathVariable Long userId) {
        UserVO userVO = userService.getUserById(userId);
        return Result.success(userVO);
    }

    /**
     * 更新用户信息
     *
     * @param userId 用户ID
     * @param nickname 昵称
     * @param avatarUrl 头像URL
     * @return 更新后的用户信息
     */
    @PutMapping("/info/{userId}")
    public Result<UserVO> updateUserInfo(
            @PathVariable Long userId,
            @RequestParam(required = false) String nickname,
            @RequestParam(required = false) String avatarUrl) {
        UserVO userVO = userService.updateUserInfo(userId, nickname, avatarUrl);
        return Result.success(userVO);
    }

    /**
     * 绑定手机号
     *
     * @param userId 用户ID
     * @param phone 手机号
     * @return 更新后的用户信息
     */
    @PostMapping("/{userId}/bind-phone")
    public Result<UserVO> bindPhone(
            @PathVariable Long userId,
            @RequestParam String phone) {
        UserVO userVO = userService.bindPhone(userId, phone);
        return Result.success(userVO);
    }

    /**
     * 获取推荐用户数量
     *
     * @param userId 推荐人用户ID
     * @return 推荐用户数量
     */
    @GetMapping("/{userId}/referral-count")
    public Result<Long> getReferralCount(@PathVariable Long userId) {
        Long count = userService.getReferralCount(userId);
        return Result.success(count);
    }
}
