package com.beauty.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.beauty.entity.OrderEvent;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 订单事件日志Mapper接口
 * 提供订单事件日志的数据库访问操作
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Mapper
public interface OrderEventMapper extends BaseMapper<OrderEvent> {

    /**
     * 根据订单ID查询事件列表
     *
     * @param orderId 订单ID
     * @return 事件列表
     */
    List<OrderEvent> selectByOrderId(@Param("orderId") Long orderId);
}
