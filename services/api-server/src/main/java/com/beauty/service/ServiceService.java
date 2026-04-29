package com.beauty.service;

import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.beauty.common.BusinessException;
import com.beauty.dto.ServiceCreateRequest;
import com.beauty.dto.ServiceStatusRequest;
import com.beauty.dto.ServiceUpdateRequest;
import com.beauty.entity.ServiceItem;
import com.beauty.mapper.ServiceItemMapper;
import com.beauty.util.IdGeneratorUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 服务项目服务类
 *
 * @author 后端开发团队
 * @version 1.0.0
 * <p>
 * 功能说明：
 * 1. 服务项目CRUD操作
 * 2. 服务项目上下架管理
 * 3. 服务分类统计
 * </p>
 */
@Service
public class ServiceService {

    /**
     * 日志记录器
     */
    private static final Logger log = LoggerFactory.getLogger(ServiceService.class);

    /**
     * 服务项目Mapper
     */
    private final ServiceItemMapper serviceItemMapper;

    /**
     * 商户服务
     */
    private final MerchantService merchantService;

    /**
     * 构造函数
     *
     * @param serviceItemMapper 服务项目Mapper
     * @param merchantService   商户服务
     */
    public ServiceService(ServiceItemMapper serviceItemMapper, MerchantService merchantService) {
        this.serviceItemMapper = serviceItemMapper;
        this.merchantService = merchantService;
    }

    /**
     * 创建服务项目
     *
     * @param request 创建请求
     * @return 创建后的服务项目ID
     */
    @Transactional(rollbackFor = Exception.class)
    public String createService(ServiceCreateRequest request) {
        // 校验商户是否存在
        merchantService.getMerchantById(request.getMerchantId());

        // 构建实体
        ServiceItem service = new ServiceItem();
        service.setServiceId(IdGeneratorUtil.generateServiceId());
        service.setName(request.getName());
        service.setDescription(request.getDescription());
        service.setPrice(request.getPrice());
        service.setOriginalPrice(request.getOriginalPrice());
        service.setDuration(request.getDuration());
        service.setCategory(request.getCategory());
        service.setCoverImage(request.getCoverImage());
        if (request.getDetailImages() != null) {
            service.setDetailImages(JSON.toJSONString(request.getDetailImages()));
        }
        service.setMerchantId(request.getMerchantId());
        service.setSortOrder(request.getSortOrder() != null ? request.getSortOrder() : 0);
        service.setStatus("ENABLED");

        log.info("创建服务项目: serviceId={}, name={}, merchantId={}",
                service.getServiceId(), service.getName(), service.getMerchantId());
        serviceItemMapper.insert(service);

        return service.getServiceId();
    }

    /**
     * 根据ID查询服务项目
     *
     * @param serviceId 服务项目ID
     * @return 服务项目信息
     */
    public ServiceItem getServiceById(String serviceId) {
        ServiceItem service = serviceItemMapper.selectById(serviceId);
        if (service == null) {
            log.warn("服务项目不存在: serviceId={}", serviceId);
            throw new BusinessException("服务项目不存在");
        }
        return service;
    }

    /**
     * 查询服务项目列表（分页）
     *
     * @param merchantId 商户ID
     * @param category    分类
     * @param status      状态
     * @param keyword     搜索关键词
     * @param page        页码
     * @param pageSize    每页条数
     * @return 分页后的服务项目列表
     */
    public IPage<ServiceItem> getServiceList(String merchantId, String category, String status, String keyword, int page, int pageSize) {
        LambdaQueryWrapper<ServiceItem> wrapper = new LambdaQueryWrapper<>();

        // 商户筛选
        if (merchantId != null && !merchantId.isEmpty()) {
            wrapper.eq(ServiceItem::getMerchantId, merchantId);
        }

        // 分类筛选
        if (category != null && !category.isEmpty()) {
            wrapper.eq(ServiceItem::getCategory, category);
        }

        // 状态筛选
        if (status != null && !status.isEmpty()) {
            wrapper.eq(ServiceItem::getStatus, status);
        }

        // 关键词搜索
        if (keyword != null && !keyword.isEmpty()) {
            wrapper.like(ServiceItem::getName, keyword);
        }

        // 按排序权重和创建时间倒序
        wrapper.orderByDesc(ServiceItem::getSortOrder)
                .orderByDesc(ServiceItem::getCreatedAt);

        // 分页查询
        Page<ServiceItem> pageParam = new Page<>(page, pageSize);
        return serviceItemMapper.selectPage(pageParam, wrapper);
    }

    /**
     * 更新服务项目信息
     *
     * @param serviceId 服务项目ID
     * @param request   更新请求
     * @return 更新后的服务项目信息
     */
    public ServiceItem updateService(String serviceId, ServiceUpdateRequest request) {
        // 检查服务项目是否存在
        ServiceItem existingService = getServiceById(serviceId);

        // 更新非空字段
        if (request.getName() != null) {
            existingService.setName(request.getName());
        }
        if (request.getDescription() != null) {
            existingService.setDescription(request.getDescription());
        }
        if (request.getPrice() != null) {
            existingService.setPrice(request.getPrice());
        }
        if (request.getOriginalPrice() != null) {
            existingService.setOriginalPrice(request.getOriginalPrice());
        }
        if (request.getDuration() != null) {
            existingService.setDuration(request.getDuration());
        }
        if (request.getCategory() != null) {
            existingService.setCategory(request.getCategory());
        }
        if (request.getCoverImage() != null) {
            existingService.setCoverImage(request.getCoverImage());
        }
        if (request.getDetailImages() != null) {
            existingService.setDetailImages(JSON.toJSONString(request.getDetailImages()));
        }
        if (request.getSortOrder() != null) {
            existingService.setSortOrder(request.getSortOrder());
        }

        log.info("更新服务项目: serviceId={}", serviceId);
        serviceItemMapper.updateById(existingService);

        return existingService;
    }

    /**
     * 更新服务项目状态（上下架）
     *
     * @param serviceId 服务项目ID
     * @param status    新状态
     * @return 更新后的服务项目信息
     */
    public ServiceItem updateServiceStatus(String serviceId, String status) {
        // 检查服务项目是否存在
        ServiceItem service = getServiceById(serviceId);

        // 更新状态
        service.setStatus(status);
        log.info("更新服务项目状态: serviceId={}, status={}", serviceId, status);
        serviceItemMapper.updateById(service);

        return service;
    }

    /**
     * 获取服务分类列表
     *
     * @return 分类及其数量列表
     */
    public List<ServiceCategoryVO> getCategories() {
        LambdaQueryWrapper<ServiceItem> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ServiceItem::getStatus, "ENABLED")
                .groupBy(ServiceItem::getCategory)
                .select(ServiceItem::getCategory);
        List<ServiceItem> services = serviceItemMapper.selectList(wrapper);

        return services.stream()
                .map(s -> {
                    ServiceCategoryVO vo = new ServiceCategoryVO();
                    vo.setCategory(s.getCategory());
                    // 统计该分类的数量
                    LambdaQueryWrapper<ServiceItem> countWrapper = new LambdaQueryWrapper<>();
                    countWrapper.eq(ServiceItem::getCategory, s.getCategory())
                            .eq(ServiceItem::getStatus, "ENABLED");
                    vo.setCount(serviceItemMapper.selectCount(countWrapper).intValue());
                    return vo;
                })
                .toList();
    }

    /**
     * 服务分类VO
     */
    public static class ServiceCategoryVO {
        private String category;
        private Integer count;

        public String getCategory() {
            return category;
        }

        public void setCategory(String category) {
            this.category = category;
        }

        public Integer getCount() {
            return count;
        }

        public void setCount(Integer count) {
            this.count = count;
        }
    }
}
