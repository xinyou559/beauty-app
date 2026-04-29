package com.beauty.service;

import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.beauty.common.BusinessException;
import com.beauty.common.ResultCode;
import com.beauty.dto.AvailableSlotResponse;
import com.beauty.dto.TechnicianScheduleRequest;
import com.beauty.entity.Technician;
import com.beauty.entity.TechnicianSchedule;
import com.beauty.mapper.TechnicianMapper;
import com.beauty.mapper.TechnicianScheduleMapper;
import com.beauty.util.IdGeneratorUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * 技师服务类
 *
 * @author 后端开发团队
 * @version 1.0.0
 * <p>
 * 功能说明：
 * 1. 技师CRUD操作
 * 2. 技师班次配置
 * 3. 可用时段查询
 * </p>
 */
@Service
public class TechnicianService {

    /**
     * 日志记录器
     */
    private static final Logger log = LoggerFactory.getLogger(TechnicianService.class);

    /**
     * 日期格式化器
     */
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    /**
     * 技师Mapper
     */
    private final TechnicianMapper technicianMapper;

    /**
     * 技师班次Mapper
     */
    private final TechnicianScheduleMapper scheduleMapper;

    /**
     * 商户服务（用于校验商户存在性）
     */
    private final MerchantService merchantService;

    /**
     * 构造函数
     *
     * @param technicianMapper 技师Mapper
     * @param scheduleMapper   技师班次Mapper
     * @param merchantService  商户服务
     */
    public TechnicianService(TechnicianMapper technicianMapper,
                             TechnicianScheduleMapper scheduleMapper,
                             MerchantService merchantService) {
        this.technicianMapper = technicianMapper;
        this.scheduleMapper = scheduleMapper;
        this.merchantService = merchantService;
    }

    /**
     * 创建技师
     *
     * @param technician 技师信息
     * @return 创建后的技师ID
     */
    @Transactional(rollbackFor = Exception.class)
    public String createTechnician(Technician technician) {
        // 校验商户是否存在
        merchantService.getMerchantById(technician.getMerchantId());

        // 生成技师ID
        technician.setTechnicianId(IdGeneratorUtil.generateTechnicianId());
        // 设置初始状态为启用
        technician.setStatus("ENABLED");

        log.info("创建技师: technicianId={}, name={}, merchantId={}",
                technician.getTechnicianId(), technician.getName(), technician.getMerchantId());
        technicianMapper.insert(technician);

        return technician.getTechnicianId();
    }

    /**
     * 根据ID查询技师
     *
     * @param technicianId 技师ID
     * @return 技师信息
     */
    public Technician getTechnicianById(String technicianId) {
        Technician technician = technicianMapper.selectById(technicianId);
        if (technician == null) {
            log.warn("技师不存在: technicianId={}", technicianId);
            throw new BusinessException(ResultCode.TECHNICIAN_NOT_FOUND.getCode(), ResultCode.TECHNICIAN_NOT_FOUND.getMessage());
        }
        return technician;
    }

    /**
     * 查询技师列表（分页）
     *
     * @param merchantId 商户ID
     * @param keyword     搜索关键词
     * @param status      技师状态
     * @param page        页码
     * @param pageSize    每页条数
     * @return 分页后的技师列表
     */
    public IPage<Technician> getTechnicianList(String merchantId, String keyword, String status, int page, int pageSize) {
        LambdaQueryWrapper<Technician> wrapper = new LambdaQueryWrapper<>();

        // 商户筛选
        if (merchantId != null && !merchantId.isEmpty()) {
            wrapper.eq(Technician::getMerchantId, merchantId);
        }

        // 关键词搜索（姓名或电话）
        if (keyword != null && !keyword.isEmpty()) {
            wrapper.and(w -> w.like(Technician::getName, keyword)
                    .or()
                    .like(Technician::getPhone, keyword));
        }

        // 状态筛选
        if (status != null && !status.isEmpty()) {
            wrapper.eq(Technician::getStatus, status);
        }

        // 按创建时间倒序
        wrapper.orderByDesc(Technician::getCreatedAt);

        // 分页查询
        Page<Technician> pageParam = new Page<>(page, pageSize);
        return technicianMapper.selectPage(pageParam, wrapper);
    }

    /**
     * 更新技师信息
     *
     * @param technicianId 技师ID
     * @param technician   更新的技师信息
     * @return 更新后的技师信息
     */
    public Technician updateTechnician(String technicianId, Technician technician) {
        // 检查技师是否存在
        Technician existingTechnician = getTechnicianById(technicianId);

        // 更新非空字段
        if (technician.getName() != null) {
            existingTechnician.setName(technician.getName());
        }
        if (technician.getPhone() != null) {
            existingTechnician.setPhone(technician.getPhone());
        }
        if (technician.getAvatar() != null) {
            existingTechnician.setAvatar(technician.getAvatar());
        }
        if (technician.getTitle() != null) {
            existingTechnician.setTitle(technician.getTitle());
        }
        if (technician.getIntroduction() != null) {
            existingTechnician.setIntroduction(technician.getIntroduction());
        }

        log.info("更新技师: technicianId={}", technicianId);
        technicianMapper.updateById(existingTechnician);

        return existingTechnician;
    }

    /**
     * 配置技师班次
     *
     * @param technicianId 技师ID
     * @param request       班次配置请求
     * @return 班次ID
     */
    @Transactional(rollbackFor = Exception.class)
    public String configureSchedule(String technicianId, TechnicianScheduleRequest request) {
        // 检查技师是否存在
        getTechnicianById(technicianId);

        // 解析日期
        LocalDate startDate = LocalDate.parse(request.getStartDate(), DATE_FORMATTER);
        LocalDate endDate = null;
        if (request.getEndDate() != null && !request.getEndDate().isEmpty()) {
            endDate = LocalDate.parse(request.getEndDate(), DATE_FORMATTER);
        }

        // 校验日期范围
        if (endDate != null && endDate.isBefore(startDate)) {
            throw new BusinessException(ResultCode.PARAM_INVALID.getCode(), "结束日期不能早于开始日期");
        }

        // 临时班次必须有结束日期
        if ("TEMPORARY".equals(request.getScheduleType()) && endDate == null) {
            throw new BusinessException(ResultCode.PARAM_INVALID.getCode(), "临时班次必须指定结束日期");
        }

        // 删除该技师的所有班次配置（简化处理，实际可能需要更复杂的逻辑）
        LambdaQueryWrapper<TechnicianSchedule> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TechnicianSchedule::getTechnicianId, technicianId);
        scheduleMapper.delete(wrapper);

        // 创建新的班次配置
        TechnicianSchedule schedule = new TechnicianSchedule();
        schedule.setScheduleId(IdGeneratorUtil.generateShortUuid());
        schedule.setTechnicianId(technicianId);
        schedule.setScheduleType(request.getScheduleType());
        schedule.setStartDate(startDate);
        schedule.setEndDate(endDate);
        schedule.setSlots(JSON.toJSONString(request.getSlots()));

        log.info("配置技师班次: technicianId={}, scheduleType={}, slots={}",
                technicianId, request.getScheduleType(), request.getSlots());
        scheduleMapper.insert(schedule);

        return schedule.getScheduleId();
    }

    /**
     * 查询技师可用时段
     *
     * @param technicianId 技师ID
     * @param date          查询日期
     * @return 可用时段列表
     */
    public List<AvailableSlotResponse> getAvailableSlots(String technicianId, String date) {
        // 检查技师是否存在
        Technician technician = getTechnicianById(technicianId);

        // 解析日期
        LocalDate queryDate = LocalDate.parse(date, DATE_FORMATTER);

        // 查询班次配置
        LambdaQueryWrapper<TechnicianSchedule> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TechnicianSchedule::getTechnicianId, technicianId)
                .le(TechnicianSchedule::getStartDate, queryDate)
                .ge(TechnicianSchedule::getEndDate, queryDate);
        TechnicianSchedule schedule = scheduleMapper.selectOne(wrapper);

        // 构建可用时段列表（0-上午，1-下午，2-晚上）
        List<AvailableSlotResponse> slots = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            AvailableSlotResponse slotResponse = new AvailableSlotResponse();
            slotResponse.setSlot(i);

            if (schedule != null) {
                // 检查该时段是否在班次配置中
                List<Integer> configuredSlots = JSON.parseArray(schedule.getSlots(), Integer.class);
                if (configuredSlots.contains(i)) {
                    slotResponse.setAvailable(true);
                } else {
                    slotResponse.setAvailable(false);
                    slotResponse.setReason("不在班次时间内");
                }
            } else {
                // 无班次配置则不可用
                slotResponse.setAvailable(false);
                slotResponse.setReason("未配置班次");
            }

            // 如果技师被禁用，也不可用
            if ("DISABLED".equals(technician.getStatus())) {
                slotResponse.setAvailable(false);
                slotResponse.setReason("技师已禁用");
            }

            slots.add(slotResponse);
        }

        return slots;
    }

    /**
     * 更新技师状态（启用/禁用）
     *
     * @param technicianId 技师ID
     * @param status        新状态
     * @return 更新后的技师信息
     */
    public Technician updateTechnicianStatus(String technicianId, String status) {
        // 检查技师是否存在
        Technician technician = getTechnicianById(technicianId);

        // 更新状态
        technician.setStatus(status);
        log.info("更新技师状态: technicianId={}, status={}", technicianId, status);
        technicianMapper.updateById(technician);

        return technician;
    }
}
