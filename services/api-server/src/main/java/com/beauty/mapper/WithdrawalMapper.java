package com.beauty.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.beauty.entity.Withdrawal;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 提现记录Mapper接口
 * 提供提现记录的数据库访问操作
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Mapper
public interface WithdrawalMapper extends BaseMapper<Withdrawal> {

    /**
     * 根据用户ID查询提现记录列表（分页）
     *
     * @param userId 用户ID
     * @param offset 偏移量
     * @param limit 每页数量
     * @return 提现记录列表
     */
    List<Withdrawal> selectByUserIdWithPage(@Param("userId") Long userId,
                                             @Param("offset") Long offset,
                                             @Param("limit") Integer limit);

    /**
     * 根据状态查询提现记录列表（分页）
     *
     * @param status 提现状态
     * @param offset 偏移量
     * @param limit 每页数量
     * @return 提现记录列表
     */
    List<Withdrawal> selectByStatusWithPage(@Param("status") Integer status,
                                             @Param("offset") Long offset,
                                             @Param("limit") Integer limit);

    /**
     * 根据提现单号查询
     *
     * @param withdrawalNo 提现单号
     * @return 提现记录
     */
    @Select("SELECT * FROM withdrawal WHERE withdrawal_no = #{withdrawalNo} AND deleted = 0 LIMIT 1")
    Withdrawal selectByWithdrawalNo(@Param("withdrawalNo") String withdrawalNo);
}
