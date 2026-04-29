package com.beauty.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.beauty.entity.BalanceLog;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 余额变动日志Mapper接口
 * 提供余额变动日志的数据库访问操作
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Mapper
public interface BalanceLogMapper extends BaseMapper<BalanceLog> {

    /**
     * 根据用户ID查询余额变动日志列表（分页）
     *
     * @param userId 用户ID
     * @param offset 偏移量
     * @param limit 每页数量
     * @return 余额变动日志列表
     */
    List<BalanceLog> selectByUserIdWithPage(@Param("userId") Long userId,
                                            @Param("offset") Long offset,
                                            @Param("limit") Integer limit);
}
