package com.beauty.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.beauty.common.BusinessException;
import com.beauty.dto.BannerCreateRequest;
import com.beauty.dto.BannerStatusRequest;
import com.beauty.dto.BannerUpdateRequest;
import com.beauty.entity.Banner;
import com.beauty.mapper.BannerMapper;
import com.beauty.util.IdGeneratorUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * Banner服务类
 *
 * @author 后端开发团队
 * @version 1.0.0
 * <p>
 * 功能说明：
 * 1. Banner CRUD操作
 * 2. Banner状态管理
 * </p>
 */
@Service
public class BannerService {

    /**
     * 日志记录器
     */
    private static final Logger log = LoggerFactory.getLogger(BannerService.class);

    /**
     * Banner Mapper
     */
    private final BannerMapper bannerMapper;

    /**
     * 构造函数
     *
     * @param bannerMapper Banner Mapper
     */
    public BannerService(BannerMapper bannerMapper) {
        this.bannerMapper = bannerMapper;
    }

    /**
     * 创建Banner
     *
     * @param request 创建请求
     * @return 创建后的Banner ID
     */
    @Transactional(rollbackFor = Exception.class)
    public String createBanner(BannerCreateRequest request) {
        // 构建实体
        Banner banner = new Banner();
        banner.setBannerId(IdGeneratorUtil.generateShortUuid());
        banner.setTitle(request.getTitle());
        banner.setImageUrl(request.getImageUrl());
        banner.setLinkUrl(request.getLinkUrl());
        banner.setLinkType(request.getLinkType() != null ? request.getLinkType() : "NONE");
        banner.setPagePath(request.getPagePath());
        banner.setSortOrder(request.getSortOrder() != null ? request.getSortOrder() : 0);
        banner.setStatus("ENABLED");
        banner.setStartTime(request.getStartTime());
        banner.setEndTime(request.getEndTime());

        log.info("创建Banner: bannerId={}, title={}", banner.getBannerId(), banner.getTitle());
        bannerMapper.insert(banner);

        return banner.getBannerId();
    }

    /**
     * 根据ID查询Banner
     *
     * @param bannerId Banner ID
     * @return Banner信息
     */
    public Banner getBannerById(String bannerId) {
        Banner banner = bannerMapper.selectById(bannerId);
        if (banner == null) {
            log.warn("Banner不存在: bannerId={}", bannerId);
            throw new BusinessException("Banner不存在");
        }
        return banner;
    }

    /**
     * 查询Banner列表（分页）
     *
     * @param status   状态
     * @param page     页码
     * @param pageSize 每页条数
     * @return 分页后的Banner列表
     */
    public IPage<Banner> getBannerList(String status, int page, int pageSize) {
        LambdaQueryWrapper<Banner> wrapper = new LambdaQueryWrapper<>();

        // 状态筛选
        if (status != null && !status.isEmpty()) {
            wrapper.eq(Banner::getStatus, status);
        }

        // 按排序权重和创建时间倒序
        wrapper.orderByDesc(Banner::getSortOrder)
                .orderByDesc(Banner::getCreatedAt);

        // 分页查询
        Page<Banner> pageParam = new Page<>(page, pageSize);
        return bannerMapper.selectPage(pageParam, wrapper);
    }

    /**
     * 获取有效Banner列表（当前时间在展示时间范围内）
     *
     * @return 有效Banner列表
     */
    public IPage<Banner> getActiveBannerList(int page, int pageSize) {
        LambdaQueryWrapper<Banner> wrapper = new LambdaQueryWrapper<>();

        // 只查询启用的
        wrapper.eq(Banner::getStatus, "ENABLED");

        // 当前时间在展示时间范围内
        LocalDateTime now = LocalDateTime.now();
        wrapper.and(w -> w.isNull(Banner::getStartTime)
                .or()
                .le(Banner::getStartTime, now));
        wrapper.and(w -> w.isNull(Banner::getEndTime)
                .or()
                .ge(Banner::getEndTime, now));

        // 按排序权重和创建时间倒序
        wrapper.orderByDesc(Banner::getSortOrder)
                .orderByDesc(Banner::getCreatedAt);

        // 分页查询
        Page<Banner> pageParam = new Page<>(page, pageSize);
        return bannerMapper.selectPage(pageParam, wrapper);
    }

    /**
     * 更新Banner信息
     *
     * @param bannerId Banner ID
     * @param request  更新请求
     * @return 更新后的Banner信息
     */
    public Banner updateBanner(String bannerId, BannerUpdateRequest request) {
        // 检查Banner是否存在
        Banner existingBanner = getBannerById(bannerId);

        // 更新非空字段
        if (request.getTitle() != null) {
            existingBanner.setTitle(request.getTitle());
        }
        if (request.getImageUrl() != null) {
            existingBanner.setImageUrl(request.getImageUrl());
        }
        if (request.getLinkUrl() != null) {
            existingBanner.setLinkUrl(request.getLinkUrl());
        }
        if (request.getLinkType() != null) {
            existingBanner.setLinkType(request.getLinkType());
        }
        if (request.getPagePath() != null) {
            existingBanner.setPagePath(request.getPagePath());
        }
        if (request.getSortOrder() != null) {
            existingBanner.setSortOrder(request.getSortOrder());
        }
        if (request.getStartTime() != null) {
            existingBanner.setStartTime(request.getStartTime());
        }
        if (request.getEndTime() != null) {
            existingBanner.setEndTime(request.getEndTime());
        }

        log.info("更新Banner: bannerId={}", bannerId);
        bannerMapper.updateById(existingBanner);

        return existingBanner;
    }

    /**
     * 更新Banner状态
     *
     * @param bannerId Banner ID
     * @param status  新状态
     * @return 更新后的Banner信息
     */
    public Banner updateBannerStatus(String bannerId, String status) {
        // 检查Banner是否存在
        Banner banner = getBannerById(bannerId);

        // 更新状态
        banner.setStatus(status);
        log.info("更新Banner状态: bannerId={}, status={}", bannerId, status);
        bannerMapper.updateById(banner);

        return banner;
    }

    /**
     * 删除Banner
     *
     * @param bannerId Banner ID
     */
    public void deleteBanner(String bannerId) {
        // 检查Banner是否存在
        getBannerById(bannerId);

        log.info("删除Banner: bannerId={}", bannerId);
        bannerMapper.deleteById(bannerId);
    }
}
