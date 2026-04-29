package com.beauty.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.beauty.common.BusinessException;
import com.beauty.dto.UserLoginDTO;
import com.beauty.dto.UserVO;
import com.beauty.entity.User;
import com.beauty.enums.UserStatus;
import com.beauty.mapper.UserMapper;
import com.beauty.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * 用户服务实现类
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;

    /**
     * 微信授权登录
     */
    @Override
    @Transactional
    public UserVO wxLogin(UserLoginDTO loginDTO) {
        // TODO: 实际项目中需要调用微信接口获取openId
        // 这里简化处理，假设code就是openId
        String openId = loginDTO.getCode();

        // 查询是否已存在用户
        User user = userMapper.selectByOpenId(openId);

        if (user == null) {
            // 创建新用户
            user = new User();
            user.setOpenId(openId);
            user.setNickname("微信用户");
            user.setStatus(UserStatus.NORMAL.getCode());
            user.setSource("miniapp");
            user.setReferrerId(loginDTO.getReferrerId());
            user.setLastLoginTime(LocalDateTime.now());
            userMapper.insert(user);
            log.info("新用户注册成功: userId={}, openId={}", user.getId(), openId);
        } else {
            // 更新最后登录时间
            user.setLastLoginTime(LocalDateTime.now());
            userMapper.updateById(user);
            log.info("用户登录成功: userId={}, openId={}", user.getId(), openId);
        }

        return UserVO.fromEntity(user);
    }

    /**
     * 根据用户ID查询用户信息
     */
    @Override
    public UserVO getUserById(Long userId) {
        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        return UserVO.fromEntity(user);
    }

    /**
     * 根据OpenID查询用户信息
     */
    @Override
    public UserVO getUserByOpenId(String openId) {
        User user = userMapper.selectByOpenId(openId);
        if (user == null) {
            return null;
        }
        return UserVO.fromEntity(user);
    }

    /**
     * 更新用户信息
     */
    @Override
    @Transactional
    public UserVO updateUserInfo(Long userId, String nickname, String avatarUrl) {
        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }

        if (nickname != null && !nickname.isBlank()) {
            user.setNickname(nickname);
        }
        if (avatarUrl != null) {
            user.setAvatarUrl(avatarUrl);
        }

        userMapper.updateById(user);
        log.info("用户信息更新成功: userId={}", userId);
        return UserVO.fromEntity(user);
    }

    /**
     * 绑定手机号
     */
    @Override
    @Transactional
    public UserVO bindPhone(Long userId, String phone) {
        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }

        // 检查手机号是否已被其他用户绑定
        User existUser = userMapper.selectByPhone(phone);
        if (existUser != null && !existUser.getId().equals(userId)) {
            throw new BusinessException("该手机号已被其他用户绑定");
        }

        user.setPhone(phone);
        userMapper.updateById(user);
        log.info("用户手机号绑定成功: userId={}, phone={}", userId, phone);
        return UserVO.fromEntity(user);
    }

    /**
     * 获取推荐用户数量
     */
    @Override
    public Long getReferralCount(Long userId) {
        return userMapper.countByReferrerId(userId);
    }
}
