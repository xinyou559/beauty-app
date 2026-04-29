package com.beauty.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.beauty.common.Result;
import com.beauty.dto.MerchantCreateRequest;
import com.beauty.dto.MerchantResponse;
import com.beauty.dto.MerchantStatusRequest;
import com.beauty.dto.MerchantUpdateRequest;
import com.beauty.entity.Merchant;
import com.beauty.service.MerchantService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 商户管理控制器
 *
 * @author 后端开发团队
 * @version 1.0.0
 * <p>
 * API路由：/api/v1/merchants
 * 功能说明：
 * 1. 商户CRUD操作
 * 2. 商户状态管理
 * </p>
 */
@RestController
@RequestMapping("/v1/merchants")
public class MerchantController {

    /**
     * 日志记录器
     */
    private static final Logger log = LoggerFactory.getLogger(MerchantController.class);

    /**
     * 商户服务
     */
    private final MerchantService merchantService;

    /**
     * 构造函数
     *
     * @param merchantService 商户服务
     */
    public MerchantController(MerchantService merchantService) {
        this.merchantService = merchantService;
    }

    /**
     * 创建商户
     * <p>
     * POST /api/v1/merchants
     *
     * @param request 创建请求
     * @return 创建结果
     */
    @PostMapping
    public Result<Map<String, Object>> createMerchant(@Valid @RequestBody MerchantCreateRequest request) {
        log.info("创建商户请求: name={}", request.getName());

        // 构建实体
        Merchant merchant = new Merchant();
        merchant.setName(request.getName());
        merchant.setContact(request.getContact());
        merchant.setPhone(request.getPhone());
        merchant.setAddress(request.getAddress());
        merchant.setDescription(request.getDescription());

        // 创建商户
        String merchantId = merchantService.createMerchant(merchant);

        // 构建响应
        Map<String, Object> data = new HashMap<>();
        data.put("merchantId", merchantId);
        data.put("name", request.getName());
        data.put("status", "ENABLED");

        return Result.success(data, "商户创建成功");
    }

    /**
     * 查询商户详情
     * <p>
     * GET /api/v1/merchants/{merchantId}
     *
     * @param merchantId 商户ID
     * @return 商户详情
     */
    @GetMapping("/{merchantId}")
    public Result<MerchantResponse> getMerchant(@PathVariable String merchantId) {
        log.info("查询商户详情: merchantId={}", merchantId);

        Merchant merchant = merchantService.getMerchantById(merchantId);
        MerchantResponse response = convertToResponse(merchant);

        return Result.success(response);
    }

    /**
     * 查询商户列表
     * <p>
     * GET /api/v1/merchants
     *
     * @param keyword  搜索关键词
     * @param status   商户状态
     * @param page     页码
     * @param pageSize 每页条数
     * @return 商户列表
     */
    @GetMapping
    public Result<Map<String, Object>> getMerchantList(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "20") int pageSize) {
        log.info("查询商户列表: keyword={}, status={}, page={}, pageSize={}", keyword, status, page, pageSize);

        IPage<Merchant> pageResult = merchantService.getMerchantList(keyword, status, page, pageSize);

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
     * 更新商户信息
     * <p>
     * PUT /api/v1/merchants/{merchantId}
     *
     * @param merchantId 商户ID
     * @param request    更新请求
     * @return 更新结果
     */
    @PutMapping("/{merchantId}")
    public Result<MerchantResponse> updateMerchant(
            @PathVariable String merchantId,
            @RequestBody MerchantUpdateRequest request) {
        log.info("更新商户: merchantId={}", merchantId);

        Merchant merchant = new Merchant();
        merchant.setName(request.getName());
        merchant.setContact(request.getContact());
        merchant.setPhone(request.getPhone());
        merchant.setAddress(request.getAddress());
        merchant.setDescription(request.getDescription());

        Merchant updated = merchantService.updateMerchant(merchantId, merchant);

        return Result.success(convertToResponse(updated), "商户更新成功");
    }

    /**
     * 更新商户状态
     * <p>
     * PUT /api/v1/merchants/{merchantId}/status
     *
     * @param merchantId 商户ID
     * @param request    状态更新请求
     * @return 更新结果
     */
    @PutMapping("/{merchantId}/status")
    public Result<MerchantResponse> updateMerchantStatus(
            @PathVariable String merchantId,
            @Valid @RequestBody MerchantStatusRequest request) {
        log.info("更新商户状态: merchantId={}, status={}", merchantId, request.getStatus());

        Merchant updated = merchantService.updateMerchantStatus(merchantId, request.getStatus());

        return Result.success(convertToResponse(updated), "状态更新成功");
    }

    /**
     * 删除商户（逻辑删除）
     * <p>
     * DELETE /api/v1/merchants/{merchantId}
     *
     * @param merchantId 商户ID
     * @return 删除结果
     */
    @DeleteMapping("/{merchantId}")
    public Result<Void> deleteMerchant(@PathVariable String merchantId) {
        log.info("删除商户: merchantId={}", merchantId);

        merchantService.deleteMerchant(merchantId);

        return Result.success(null, "商户删除成功");
    }

    /**
     * 转换实体为响应DTO
     *
     * @param merchant 商户实体
     * @return 响应DTO
     */
    private MerchantResponse convertToResponse(Merchant merchant) {
        MerchantResponse response = new MerchantResponse();
        response.setMerchantId(merchant.getMerchantId());
        response.setName(merchant.getName());
        response.setContact(merchant.getContact());
        response.setPhone(merchant.getPhone());
        response.setAddress(merchant.getAddress());
        response.setDescription(merchant.getDescription());
        response.setStatus(merchant.getStatus());
        response.setCreatedAt(merchant.getCreatedAt());
        // technicianCount暂时设为0，后续关联查询
        response.setTechnicianCount(0);
        return response;
    }
}
