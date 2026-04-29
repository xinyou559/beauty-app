package com.beauty.controller;

import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.beauty.common.Result;
import com.beauty.dto.ServiceCreateRequest;
import com.beauty.dto.ServiceResponse;
import com.beauty.dto.ServiceStatusRequest;
import com.beauty.dto.ServiceUpdateRequest;
import com.beauty.entity.ServiceItem;
import com.beauty.service.ServiceService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 服务项目管理控制器
 *
 * @author 后端开发团队
 * @version 1.0.0
 * <p>
 * API路由：/api/v1/services
 * 功能说明：
 * 1. 服务项目CRUD操作
 * 2. 服务项目上下架管理
 * 3. 服务分类查询
 * </p>
 */
@RestController
@RequestMapping("/v1/services")
public class ServiceController {

    /**
     * 日志记录器
     */
    private static final Logger log = LoggerFactory.getLogger(ServiceController.class);

    /**
     * 服务项目服务
     */
    private final ServiceService serviceService;

    /**
     * 构造函数
     *
     * @param serviceService 服务项目服务
     */
    public ServiceController(ServiceService serviceService) {
        this.serviceService = serviceService;
    }

    /**
     * 创建服务项目
     * <p>
     * POST /api/v1/services
     *
     * @param request 创建请求
     * @return 创建结果
     */
    @PostMapping
    public Result<Map<String, Object>> createService(@Valid @RequestBody ServiceCreateRequest request) {
        log.info("创建服务项目请求: name={}, merchantId={}", request.getName(), request.getMerchantId());

        String serviceId = serviceService.createService(request);

        Map<String, Object> data = new HashMap<>();
        data.put("serviceId", serviceId);
        data.put("name", request.getName());
        data.put("status", "ENABLED");

        return Result.success(data, "服务项目创建成功");
    }

    /**
     * 查询服务项目详情
     * <p>
     * GET /api/v1/services/{serviceId}
     *
     * @param serviceId 服务项目ID
     * @return 服务项目详情
     */
    @GetMapping("/{serviceId}")
    public Result<ServiceResponse> getService(@PathVariable String serviceId) {
        log.info("查询服务项目详情: serviceId={}", serviceId);

        ServiceItem service = serviceService.getServiceById(serviceId);
        ServiceResponse response = convertToResponse(service);

        return Result.success(response);
    }

    /**
     * 查询服务项目列表
     * <p>
     * GET /api/v1/services
     *
     * @param merchantId 商户ID
     * @param category   分类
     * @param status     状态
     * @param keyword    搜索关键词
     * @param page       页码
     * @param pageSize   每页条数
     * @return 服务项目列表
     */
    @GetMapping
    public Result<Map<String, Object>> getServiceList(
            @RequestParam(required = false) String merchantId,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "20") int pageSize) {
        log.info("查询服务项目列表: merchantId={}, category={}, status={}, keyword={}, page={}, pageSize={}",
                merchantId, category, status, keyword, page, pageSize);

        IPage<ServiceItem> pageResult = serviceService.getServiceList(merchantId, category, status, keyword, page, pageSize);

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
     * 更新服务项目信息
     * <p>
     * PUT /api/v1/services/{serviceId}
     *
     * @param serviceId 服务项目ID
     * @param request   更新请求
     * @return 更新结果
     */
    @PutMapping("/{serviceId}")
    public Result<ServiceResponse> updateService(
            @PathVariable String serviceId,
            @RequestBody ServiceUpdateRequest request) {
        log.info("更新服务项目: serviceId={}", serviceId);

        ServiceItem updated = serviceService.updateService(serviceId, request);

        return Result.success(convertToResponse(updated), "服务项目更新成功");
    }

    /**
     * 更新服务项目状态（上下架）
     * <p>
     * PUT /api/v1/services/{serviceId}/status
     *
     * @param serviceId 服务项目ID
     * @param request   状态更新请求
     * @return 更新结果
     */
    @PutMapping("/{serviceId}/status")
    public Result<ServiceResponse> updateServiceStatus(
            @PathVariable String serviceId,
            @Valid @RequestBody ServiceStatusRequest request) {
        log.info("更新服务项目状态: serviceId={}, status={}", serviceId, request.getStatus());

        ServiceItem updated = serviceService.updateServiceStatus(serviceId, request.getStatus());

        return Result.success(convertToResponse(updated), "状态更新成功");
    }

    /**
     * 查询服务分类列表
     * <p>
     * GET /api/v1/services/categories
     *
     * @return 分类列表
     */
    @GetMapping("/categories")
    public Result<List<Map<String, Object>>> getCategories() {
        log.info("查询服务分类列表");

        List<ServiceService.ServiceCategoryVO> categories = serviceService.getCategories();
        List<Map<String, Object>> result = categories.stream()
                .map(c -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("category", c.getCategory());
                    map.put("count", c.getCount());
                    return map;
                })
                .toList();

        return Result.success(result);
    }

    /**
     * 转换实体为响应DTO
     *
     * @param service 服务项目实体
     * @return 响应DTO
     */
    private ServiceResponse convertToResponse(ServiceItem service) {
        ServiceResponse response = new ServiceResponse();
        response.setServiceId(service.getServiceId());
        response.setName(service.getName());
        response.setDescription(service.getDescription());
        response.setPrice(service.getPrice());
        response.setOriginalPrice(service.getOriginalPrice());
        response.setDuration(service.getDuration());
        response.setCategory(service.getCategory());
        response.setCoverImage(service.getCoverImage());
        if (service.getDetailImages() != null) {
            response.setDetailImages(JSON.parseArray(service.getDetailImages(), String.class));
        }
        response.setMerchantId(service.getMerchantId());
        response.setSortOrder(service.getSortOrder());
        response.setStatus(service.getStatus());
        response.setCreatedAt(service.getCreatedAt());
        return response;
    }
}
