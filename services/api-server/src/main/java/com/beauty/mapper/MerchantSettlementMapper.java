package com.beauty.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.beauty.entity.MerchantSettlement;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 商户结算明细Mapper接口
 * 提供商户结算明细的数据库访问操作
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Mapper
public interface MerchantSettlementMapper extends BaseMapper<MerchantSettlement> {

    /**
     * 根据结算单ID查询明细列表
     *
     * @param settlementId 结算单ID
     * @return 明细列表
     */
    List<MerchantSettlement> selectBySettlementId(@Param("settlementId") Long settlementId);
}
