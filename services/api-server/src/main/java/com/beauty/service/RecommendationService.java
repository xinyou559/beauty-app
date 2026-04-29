package com.beauty.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.beauty.common.BusinessException;
import com.beauty.dto.RecommendationCreateRequest;
import com.beauty.dto.RecommendationStatusRequest;
import com.beauty.dto.RecommendationUpdateRequest;
import com.beauty.entity.Recommendation;
import com.beauty.mapper.RecommendationMapper;
import com.beauty.util.IdGeneratorUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 推荐服务类
 *
 * @author 后端开发团队
 * @version 1.0.0
 * <p>
 * 功能说明：
 * 1. 推荐 CRUD操作
 * 2. 推荐状态管理
 * </p>
 */
@Service
public class RecommendationService {

    /**
     * 日志记录器
     */
    private static final Logger log = LoggerFactory.getLogger(RecommendationService.class);

    /**
     * 推荐 Mapper
     */
    private final RecommendationMapper recommendationMapper;

    /**
     * 构造函数
     *
     * @param recommendationMapper 推荐 Mapper
     */
    public RecommendationService(RecommendationMapper recommendationMapper) {
        this.recommendationMapper = recommendationMapper;
    }

    /**
     * 创建推荐
     *
     * @param request 创建请求
     * @return 创建后的推荐 ID
     */
    @Transactional(rollbackFor = Exception.class)
    public String createRecommendation(RecommendationCreateRequest request) {
        // 构建实体
        Recommendation recommendation = new Recommendation();
        recommendation.setRecommendationId(IdGeneratorUtil.generateShortUuid());
        recommendation.setTitle(request.getTitle());
        recommendation.setType(request.getType());
        recommendation.setImageUrl(request.getImageUrl());
        recommendation.setDescription(request.getDescription());
        recommendation.setRefId(request.getRefId());
        recommendation.setSortOrder(request.getSortOrder() != null ? request.getSortOrder() : 0);
        recommendation.setStatus("ENABLED");

        log.info("创建推荐: recommendationId={}, title={}", recommendation.getRecommendationId(), recommendation.getTitle());
        recommendationMapper.insert(recommendation);

        return recommendation.getRecommendationId();
    }

    /**
     * 根据ID查询推荐
     *
     * @param recommendationId 推荐 ID
     * @return 推荐信息
     */
    public Recommendation getRecommendationById(String recommendationId) {
        Recommendation recommendation = recommendationMapper.selectById(recommendationId);
        if (recommendation == null) {
            log.warn("推荐不存在: recommendationId={}", recommendationId);
            throw new BusinessException("推荐不存在");
        }
        return recommendation;
    }

    /**
     * 查询推荐列表（分页）
     *
     * @param type    推荐类型
     * @param status  状态
     * @param page     页码
     * @param pageSize 每页条数
     * @return 分页后的推荐列表
     */
    public IPage<Recommendation> getRecommendationList(String type, String status, int page, int pageSize) {
        LambdaQueryWrapper<Recommendation> wrapper = new LambdaQueryWrapper<>();

        // 类型筛选
        if (type != null && !type.isEmpty()) {
            wrapper.eq(Recommendation::getType, type);
        }

        // 状态筛选
        if (status != null && !status.isEmpty()) {
            wrapper.eq(Recommendation::getStatus, status);
        }

        // 按排序权重和创建时间倒序
        wrapper.orderByDesc(Recommendation::getSortOrder)
                .orderByDesc(Recommendation::getCreatedAt);

        // 分页查询
        Page<Recommendation> pageParam = new Page<>(page, pageSize);
        return recommendationMapper.selectPage(pageParam, wrapper);
    }

    /**
     * 更新推荐信息
     *
     * @param recommendationId 推荐 ID
     * @param request           更新请求
     * @return 更新后的推荐信息
     */
    public Recommendation updateRecommendation(String recommendationId, RecommendationUpdateRequest request) {
        // 检查推荐是否存在
        Recommendation existing = getRecommendationById(recommendationId);

        // 更新非空字段
        if (request.getTitle() != null) {
            existing.setTitle(request.getTitle());
        }
        if (request.getType() != null) {
            existing.setType(request.getType());
        }
        if (request.getImageUrl() != null) {
            existing.setImageUrl(request.getImageUrl());
        }
        if (request.getDescription() != null) {
            existing.setDescription(request.getDescription());
        }
        if (request.getRefId() != null) {
            existing.setRefId(request.getRefId());
        }
        if (request.getSortOrder() != null) {
            existing.setSortOrder(request.getSortOrder());
        }

        log.info("更新推荐: recommendationId={}", recommendationId);
        recommendationMapper.updateById(existing);

        return existing;
    }

    /**
     * 更新推荐状态
     *
     * @param recommendationId 推荐 ID
     * @param status           新状态
     * @return 更新后的推荐信息
     */
    public Recommendation updateRecommendationStatus(String recommendationId, String status) {
        // 检查推荐是否存在
        Recommendation recommendation = getRecommendationById(recommendationId);

        // 更新状态
        recommendation.setStatus(status);
        log.info("更新推荐状态: recommendationId={}, status={}", recommendationId, status);
        recommendationMapper.updateById(recommendation);

        return recommendation;
    }

    /**
     * 删除推荐
     *
     * @param recommendationId 推荐 ID
     */
    public void deleteRecommendation(String recommendationId) {
        // 检查推荐是否存在
        getRecommendationById(recommendationId);

        log.info("删除推荐: recommendationId={}", recommendationId);
        recommendationMapper.deleteById(recommendationId);
    }
}
