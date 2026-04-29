package com.beauty.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.beauty.common.Result;
import com.beauty.dto.BannerCreateRequest;
import com.beauty.dto.BannerResponse;
import com.beauty.dto.BannerStatusRequest;
import com.beauty.dto.BannerUpdateRequest;
import com.beauty.entity.Banner;
import com.beauty.service.BannerService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * Banner管理控制器
 *
 * @author 后端开发团队
 * @version 1.0.0
 * <p>
 * API路由：/api/v1/banners
 * 功能说明：
 * 1. Banner CRUD操作
 * 2. Banner状态管理
 * </p>
 */
@RestController
@RequestMapping("/v1/banners")
public class BannerController {

    /**
     * 日志记录器
     */
    private static final Logger log = LoggerFactory.getLogger(BannerController.class);

    /**
     * Banner服务
     */
    private final BannerService bannerService;

    /**
     * 构造函数
     *
     * @param bannerService Banner服务
     */
    public BannerController(BannerService bannerService) {
        this.bannerService = bannerService;
    }

    /**
     * 创建Banner
     * <p>
     * POST /api/v1/banners
     *
     * @param request 创建请求
     * @return 创建结果
     */
    @PostMapping
    public Result<Map<String, Object>> createBanner(@Valid @RequestBody BannerCreateRequest request) {
        log.info("创建Banner请求: title={}", request.getTitle());

        String bannerId = bannerService.createBanner(request);

        Map<String, Object> data = new HashMap<>();
        data.put("bannerId", bannerId);
        data.put("title", request.getTitle());
        data.put("status", "ENABLED");

        return Result.success(data, "Banner创建成功");
    }

    /**
     * 查询Banner详情
     * <p>
     * GET /api/v1/banners/{bannerId}
     *
     * @param bannerId Banner ID
     * @return Banner详情
     */
    @GetMapping("/{bannerId}")
    public Result<BannerResponse> getBanner(@PathVariable String bannerId) {
        log.info("查询Banner详情: bannerId={}", bannerId);

        Banner banner = bannerService.getBannerById(bannerId);
        BannerResponse response = convertToResponse(banner);

        return Result.success(response);
    }

    /**
     * 查询Banner列表
     * <p>
     * GET /api/v1/banners
     *
     * @param status   状态
     * @param page     页码
     * @param pageSize 每页条数
     * @return Banner列表
     */
    @GetMapping
    public Result<Map<String, Object>> getBannerList(
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "20") int pageSize) {
        log.info("查询Banner列表: status={}, page={}, pageSize={}", status, page, pageSize);

        IPage<Banner> pageResult = bannerService.getBannerList(status, page, pageSize);

        // 转换为响应格式
        Map<String, Object> result = new HashMap<>();
        result.put("items", pageResult.getRecords().stream()
                .map(this::convertToResponse)
                .toList());
        result.put("pagination", Map.of(
                "page", pageResult.getCurrent(),
                "pageSize", pageResult.getSize(),
                "total", pageResult.getTotal(),
                "totalPages", pageResult.getPages()
        ));

        return Result.success(result);
    }

    /**
     * 更新Banner信息
     * <p>
     * PUT /api/v1/banners/{bannerId}
     *
     * @param bannerId Banner ID
     * @param request  更新请求
     * @return 更新结果
     */
    @PutMapping("/{bannerId}")
    public Result<BannerResponse> updateBanner(
            @PathVariable String bannerId,
            @RequestBody BannerUpdateRequest request) {
        log.info("更新Banner: bannerId={}", bannerId);

        Banner updated = bannerService.updateBanner(bannerId, request);

        return Result.success(convertToResponse(updated), "Banner更新成功");
    }

    /**
     * 更新Banner状态
     * <p>
     * PUT /api/v1/banners/{bannerId}/status
     *
     * @param bannerId Banner ID
     * @param request  状态更新请求
     * @return 更新结果
     */
    @PutMapping("/{bannerId}/status")
    public Result<BannerResponse> updateBannerStatus(
            @PathVariable String bannerId,
            @Valid @RequestBody BannerStatusRequest request) {
        log.info("更新Banner状态: bannerId={}, status={}", bannerId, request.getStatus());

        Banner updated = bannerService.updateBannerStatus(bannerId, request.getStatus());

        return Result.success(convertToResponse(updated), "状态更新成功");
    }

    /**
     * 删除Banner
     * <p>
     * DELETE /api/v1/banners/{bannerId}
     *
     * @param bannerId Banner ID
     * @return 删除结果
     */
    @DeleteMapping("/{bannerId}")
    public Result<Void> deleteBanner(@PathVariable String bannerId) {
        log.info("删除Banner: bannerId={}", bannerId);

        bannerService.deleteBanner(bannerId);

        return Result.success(null, "Banner删除成功");
    }

    /**
     * 转换实体为响应DTO
     *
     * @param banner Banner实体
     * @return 响应DTO
     */
    private BannerResponse convertToResponse(Banner banner) {
        BannerResponse response = new BannerResponse();
        response.setBannerId(banner.getBannerId());
        response.setTitle(banner.getTitle());
        response.setImageUrl(banner.getImageUrl());
        response.setLinkUrl(banner.getLinkUrl());
        response.setLinkType(banner.getLinkType());
        response.setPagePath(banner.getPagePath());
        response.setSortOrder(banner.getSortOrder());
        response.setStatus(banner.getStatus());
        response.setStartTime(banner.getStartTime());
        response.setEndTime(banner.getEndTime());
        response.setCreatedAt(banner.getCreatedAt());
        return response;
    }
}
