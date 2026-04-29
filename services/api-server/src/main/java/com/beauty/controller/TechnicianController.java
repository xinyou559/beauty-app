package com.beauty.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.beauty.common.Result;
import com.beauty.dto.AvailableSlotResponse;
import com.beauty.dto.TechnicianCreateRequest;
import com.beauty.dto.TechnicianResponse;
import com.beauty.dto.TechnicianScheduleRequest;
import com.beauty.dto.TechnicianStatusRequest;
import com.beauty.dto.TechnicianUpdateRequest;
import com.beauty.entity.Technician;
import com.beauty.service.TechnicianService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 技师管理控制器
 *
 * @author 后端开发团队
 * @version 1.0.0
 * <p>
 * API路由：/api/v1/technicians
 * 功能说明：
 * 1. 技师CRUD操作
 * 2. 技师班次配置
 * 3. 可用时段查询
 * </p>
 */
@RestController
@RequestMapping("/v1/technicians")
public class TechnicianController {

    /**
     * 日志记录器
     */
    private static final Logger log = LoggerFactory.getLogger(TechnicianController.class);

    /**
     * 技师服务
     */
    private final TechnicianService technicianService;

    /**
     * 构造函数
     *
     * @param technicianService 技师服务
     */
    public TechnicianController(TechnicianService technicianService) {
        this.technicianService = technicianService;
    }

    /**
     * 创建技师
     * <p>
     * POST /api/v1/technicians
     *
     * @param request 创建请求
     * @return 创建结果
     */
    @PostMapping
    public Result<Map<String, Object>> createTechnician(@Valid @RequestBody TechnicianCreateRequest request) {
        log.info("创建技师请求: name={}, merchantId={}", request.getName(), request.getMerchantId());

        // 构建实体
        Technician technician = new Technician();
        technician.setName(request.getName());
        technician.setPhone(request.getPhone());
        technician.setMerchantId(request.getMerchantId());
        technician.setAvatar(request.getAvatar());
        technician.setTitle(request.getTitle());
        technician.setIntroduction(request.getIntroduction());

        // 创建技师
        String technicianId = technicianService.createTechnician(technician);

        // 构建响应
        Map<String, Object> data = new HashMap<>();
        data.put("technicianId", technicianId);
        data.put("name", request.getName());
        data.put("merchantId", request.getMerchantId());
        data.put("status", "ENABLED");

        return Result.success(data, "技师创建成功");
    }

    /**
     * 查询技师详情
     * <p>
     * GET /api/v1/technicians/{technicianId}
     *
     * @param technicianId 技师ID
     * @return 技师详情
     */
    @GetMapping("/{technicianId}")
    public Result<TechnicianResponse> getTechnician(@PathVariable String technicianId) {
        log.info("查询技师详情: technicianId={}", technicianId);

        Technician technician = technicianService.getTechnicianById(technicianId);
        TechnicianResponse response = convertToResponse(technician);

        return Result.success(response);
    }

    /**
     * 查询技师列表
     * <p>
     * GET /api/v1/technicians
     *
     * @param merchantId 商户ID
     * @param keyword    搜索关键词
     * @param status     技师状态
     * @param page       页码
     * @param pageSize   每页条数
     * @return 技师列表
     */
    @GetMapping
    public Result<Map<String, Object>> getTechnicianList(
            @RequestParam(required = false) String merchantId,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "20") int pageSize) {
        log.info("查询技师列表: merchantId={}, keyword={}, status={}, page={}, pageSize={}",
                merchantId, keyword, status, page, pageSize);

        IPage<Technician> pageResult = technicianService.getTechnicianList(merchantId, keyword, status, page, pageSize);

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
     * 更新技师信息
     * <p>
     * PUT /api/v1/technicians/{technicianId}
     *
     * @param technicianId 技师ID
     * @param request      更新请求
     * @return 更新结果
     */
    @PutMapping("/{technicianId}")
    public Result<TechnicianResponse> updateTechnician(
            @PathVariable String technicianId,
            @RequestBody TechnicianUpdateRequest request) {
        log.info("更新技师: technicianId={}", technicianId);

        Technician technician = new Technician();
        technician.setName(request.getName());
        technician.setPhone(request.getPhone());
        technician.setAvatar(request.getAvatar());
        technician.setTitle(request.getTitle());
        technician.setIntroduction(request.getIntroduction());

        Technician updated = technicianService.updateTechnician(technicianId, technician);

        return Result.success(convertToResponse(updated), "技师更新成功");
    }

    /**
     * 配置技师班次
     * <p>
     * PUT /api/v1/technicians/{technicianId}/schedule
     *
     * @param technicianId 技师ID
     * @param request      班次配置请求
     * @return 配置结果
     */
    @PutMapping("/{technicianId}/schedule")
    public Result<Map<String, Object>> configureSchedule(
            @PathVariable String technicianId,
            @Valid @RequestBody TechnicianScheduleRequest request) {
        log.info("配置技师班次: technicianId={}, scheduleType={}", technicianId, request.getScheduleType());

        String scheduleId = technicianService.configureSchedule(technicianId, request);

        Map<String, Object> data = new HashMap<>();
        data.put("technicianId", technicianId);
        data.put("scheduleId", scheduleId);

        return Result.success(data, "班次配置成功");
    }

    /**
     * 查询技师可用时段
     * <p>
     * GET /api/v1/technicians/{technicianId}/available-slots
     *
     * @param technicianId 技师ID
     * @param date         查询日期（yyyy-MM-dd）
     * @return 可用时段列表
     */
    @GetMapping("/{technicianId}/available-slots")
    public Result<Map<String, Object>> getAvailableSlots(
            @PathVariable String technicianId,
            @RequestParam String date) {
        log.info("查询技师可用时段: technicianId={}, date={}", technicianId, date);

        List<AvailableSlotResponse> slots = technicianService.getAvailableSlots(technicianId, date);

        Map<String, Object> data = new HashMap<>();
        data.put("technicianId", technicianId);
        data.put("date", date);
        data.put("availableSlots", slots);

        return Result.success(data);
    }

    /**
     * 更新技师状态
     * <p>
     * PUT /api/v1/technicians/{technicianId}/status
     *
     * @param technicianId 技师ID
     * @param request      状态更新请求
     * @return 更新结果
     */
    @PutMapping("/{technicianId}/status")
    public Result<TechnicianResponse> updateTechnicianStatus(
            @PathVariable String technicianId,
            @Valid @RequestBody TechnicianStatusRequest request) {
        log.info("更新技师状态: technicianId={}, status={}", technicianId, request.getStatus());

        Technician updated = technicianService.updateTechnicianStatus(technicianId, request.getStatus());

        return Result.success(convertToResponse(updated), "状态更新成功");
    }

    /**
     * 转换实体为响应DTO
     *
     * @param technician 技师实体
     * @return 响应DTO
     */
    private TechnicianResponse convertToResponse(Technician technician) {
        TechnicianResponse response = new TechnicianResponse();
        response.setTechnicianId(technician.getTechnicianId());
        response.setName(technician.getName());
        response.setPhone(technician.getPhone());
        response.setMerchantId(technician.getMerchantId());
        response.setAvatar(technician.getAvatar());
        response.setTitle(technician.getTitle());
        response.setIntroduction(technician.getIntroduction());
        response.setStatus(technician.getStatus());
        response.setCreatedAt(technician.getCreatedAt());
        return response;
    }
}
