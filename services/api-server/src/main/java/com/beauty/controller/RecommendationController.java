package com.beauty.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.beauty.common.Result;
import com.beauty.dto.RecommendationCreateRequest;
import com.beauty.dto.RecommendationResponse;
import com.beauty.dto.RecommendationStatusRequest;
import com.beauty.dto.RecommendationUpdateRequest;
import com.beauty.entity.Recommendation;
import com.beauty.service.RecommendationService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 推荐管理控制器
 *
 * @author 后端开发团队
 * @version 1.0.0
 * <p>
 * API路由：/api/v1/recommendations
 * 功能说明：
 * 1. 推荐 CRUD操作
 * 2. 推荐状态管理
 * </p>
 */
@RestController
@RequestMapping("/v1/recommendations")
public class RecommendationController {

    /**
     * 日志记录器
     */
    private static final Logger log = LoggerFactory.getLogger(RecommendationController.class);

    /**
     * 推荐服务
     */
    private final RecommendationService recommendationService;

    /**
     * 构造函数
     *
     * @param recommendationService 推荐服务
     */
    public RecommendationController(RecommendationService recommendationService) {
        this.recommendationService = recommendationService;
    }

    /**
     * 创建推荐
     * <p>
     * POST /api/v1/recommendations
     *
     * @param request 创建请求
     * @return 创建结果
     */
    @PostMapping
    public Result<Map<String, Object>> createRecommendation(@Valid @RequestBody RecommendationCreateRequest request) {
        log.info("创建推荐请求: title={}, type={}", request.getTitle(), request.getType());

        String recommendationId = recommendationService.createRecommendation(request);

        Map<String, Object> data = new HashMap<>();
        data.put("recommendationId", recommendationId);
        data.put("title", request.getTitle());
        data.put("type", request.getType());
        data.put("status", "ENABLED");

        return Result.success(data, "推荐创建成功");
    }

    /**
     * 查询推荐详情
     * <p>
     * GET /api/v1/recommendations/{recommendationId}
     *
     * @param recommendationId 推荐 ID
     * @return 推荐详情
     */
    @GetMapping("/{recommendationId}")
    public Result<RecommendationResponse> getRecommendation(@PathVariable String recommendationId) {
        log.info("查询推荐详情: recommendationId={}", recommendationId);

        Recommendation recommendation = recommendationService.getRecommendationById(recommendationId);
        RecommendationResponse response = convertToResponse(recommendation);

        return Result.success(response);
    }

    /**
     * 查询推荐列表
     * <p>
     * GET /api/v1/recommendations
     *
     * @param type     推荐类型
     * @param status   状态
     * @param page     页码
     * @param pageSize 每页条数
     * @return 推荐列表
     */
    @GetMapping
    public Result<Map<String, Object>> getRecommendationList(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "20") int pageSize) {
        log.info("查询推荐列表: type={}, status={}, page={}, pageSize={}", type, status, page, pageSize);

        IPage<Recommendation> pageResult = recommendationService.getRecommendationList(type, status, page, pageSize);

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
     * 更新推荐信息
     * <p>
     * PUT /api/v1/recommendations/{recommendationId}
     *
     * @param recommendationId 推荐 ID
     * @param request          更新请求
     * @return 更新结果
     */
    @PutMapping("/{recommendationId}")
    public Result<RecommendationResponse> updateRecommendation(
            @PathVariable String recommendationId,
            @RequestBody RecommendationUpdateRequest request) {
        log.info("更新推荐: recommendationId={}", recommendationId);

        Recommendation updated = recommendationService.updateRecommendation(recommendationId, request);

        return Result.success(convertToResponse(updated), "推荐更新成功");
    }

    /**
     * 更新推荐状态
     * <p>
     * PUT /api/v1/recommendations/{recommendationId}/status
     *
     * @param recommendationId 推荐 ID
     * @param request          状态更新请求
     * @return 更新结果
     */
    @PutMapping("/{recommendationId}/status")
    public Result<RecommendationResponse> updateRecommendationStatus(
            @PathVariable String recommendationId,
            @Valid @RequestBody RecommendationStatusRequest request) {
        log.info("更新推荐状态: recommendationId={}, status={}", recommendationId, request.getStatus());

        Recommendation updated = recommendationService.updateRecommendationStatus(recommendationId, request.getStatus());

        return Result.success(convertToResponse(updated), "状态更新成功");
    }

    /**
     * 删除推荐
     * <p>
     * DELETE /api/v1/recommendations/{recommendationId}
     *
     * @param recommendationId 推荐 ID
     * @return 删除结果
     */
    @DeleteMapping("/{recommendationId}")
    public Result<Void> deleteRecommendation(@PathVariable String recommendationId) {
        log.info("删除推荐: recommendationId={}", recommendationId);

        recommendationService.deleteRecommendation(recommendationId);

        return Result.success(null, "推荐删除成功");
    }

    /**
     * 转换实体为响应DTO
     *
     * @param recommendation 推荐实体
     * @return 响应DTO
     */
    private RecommendationResponse convertToResponse(Recommendation recommendation) {
        RecommendationResponse response = new RecommendationResponse();
        response.setRecommendationId(recommendation.getRecommendationId());
        response.setTitle(recommendation.getTitle());
        response.setType(recommendation.getType());
        response.setImageUrl(recommendation.getImageUrl());
        response.setDescription(recommendation.getDescription());
        response.setRefId(recommendation.getRefId());
        response.setSortOrder(recommendation.getSortOrder());
        response.setStatus(recommendation.getStatus());
        response.setCreatedAt(recommendation.getCreatedAt());
        return response;
    }
}
