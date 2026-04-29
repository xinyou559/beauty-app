package com.beauty.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.beauty.common.BusinessException;
import com.beauty.common.ResultCode;
import com.beauty.entity.Merchant;
import com.beauty.mapper.MerchantMapper;
import com.beauty.util.IdGeneratorUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 商户服务类
 *
 * @author 后端开发团队
 * @version 1.0.0
 * <p>
 * 功能说明：
 * 1. 商户CRUD操作
 * 2. 商户状态管理（启用/禁用）
 * 3. 商户查询（单个、列表）
 * </p>
 */
@Service
public class MerchantService {

    /**
     * 日志记录器
     */
    private static final Logger log = LoggerFactory.getLogger(MerchantService.class);

    /**
     * 商户Mapper
     */
    private final MerchantMapper merchantMapper;

    /**
     * 构造函数
     *
     * @param merchantMapper 商户Mapper
     */
    public MerchantService(MerchantMapper merchantMapper) {
        this.merchantMapper = merchantMapper;
    }

    /**
     * 创建商户
     *
     * @param merchant 商户信息
     * @return 创建后的商户ID
     */
    public String createMerchant(Merchant merchant) {
        // 生成商户ID
        merchant.setMerchantId(IdGeneratorUtil.generateMerchantId());
        // 设置初始状态为启用
        merchant.setStatus("ENABLED");

        log.info("创建商户: merchantId={}, name={}", merchant.getMerchantId(), merchant.getName());
        merchantMapper.insert(merchant);

        return merchant.getMerchantId();
    }

    /**
     * 根据ID查询商户
     *
     * @param merchantId 商户ID
     * @return 商户信息
     */
    public Merchant getMerchantById(String merchantId) {
        Merchant merchant = merchantMapper.selectById(merchantId);
        if (merchant == null) {
            log.warn("商户不存在: merchantId={}", merchantId);
            throw new BusinessException(ResultCode.MERCHANT_NOT_FOUND.getCode(), ResultCode.MERCHANT_NOT_FOUND.getMessage());
        }
        return merchant;
    }

    /**
     * 查询商户列表（分页）
     *
     * @param keyword   搜索关键词
     * @param status    商户状态
     * @param page      页码
     * @param pageSize  每页条数
     * @return 分页后的商户列表
     */
    public IPage<Merchant> getMerchantList(String keyword, String status, int page, int pageSize) {
        LambdaQueryWrapper<Merchant> wrapper = new LambdaQueryWrapper<>();

        // 关键词搜索（名称或电话）
        if (keyword != null && !keyword.isEmpty()) {
            wrapper.and(w -> w.like(Merchant::getName, keyword)
                    .or()
                    .like(Merchant::getPhone, keyword));
        }

        // 状态筛选
        if (status != null && !status.isEmpty()) {
            wrapper.eq(Merchant::getStatus, status);
        }

        // 按创建时间倒序
        wrapper.orderByDesc(Merchant::getCreatedAt);

        // 分页查询
        Page<Merchant> pageParam = new Page<>(page, pageSize);
        return merchantMapper.selectPage(pageParam, wrapper);
    }

    /**
     * 更新商户信息
     *
     * @param merchantId 商户ID
     * @param merchant   更新的商户信息
     * @return 更新后的商户信息
     */
    public Merchant updateMerchant(String merchantId, Merchant merchant) {
        // 检查商户是否存在
        Merchant existingMerchant = getMerchantById(merchantId);

        // 更新非空字段
        if (merchant.getName() != null) {
            existingMerchant.setName(merchant.getName());
        }
        if (merchant.getContact() != null) {
            existingMerchant.setContact(merchant.getContact());
        }
        if (merchant.getPhone() != null) {
            existingMerchant.setPhone(merchant.getPhone());
        }
        if (merchant.getAddress() != null) {
            existingMerchant.setAddress(merchant.getAddress());
        }
        if (merchant.getDescription() != null) {
            existingMerchant.setDescription(merchant.getDescription());
        }

        log.info("更新商户: merchantId={}", merchantId);
        merchantMapper.updateById(existingMerchant);

        return existingMerchant;
    }

    /**
     * 更新商户状态（启用/禁用）
     *
     * @param merchantId 商户ID
     * @param status     新状态
     * @return 更新后的商户信息
     */
    public Merchant updateMerchantStatus(String merchantId, String status) {
        // 检查商户是否存在
        Merchant merchant = getMerchantById(merchantId);

        // 更新状态
        merchant.setStatus(status);
        log.info("更新商户状态: merchantId={}, status={}", merchantId, status);
        merchantMapper.updateById(merchant);

        return merchant;
    }

    /**
     * 删除商户（逻辑删除）
     *
     * @param merchantId 商户ID
     */
    public void deleteMerchant(String merchantId) {
        // 检查商户是否存在
        getMerchantById(merchantId);

        log.info("删除商户: merchantId={}", merchantId);
        merchantMapper.deleteById(merchantId);
    }

    /**
     * 统计商户总数
     *
     * @return 商户总数
     */
    public long countMerchants() {
        return merchantMapper.selectCount(null);
    }
}
