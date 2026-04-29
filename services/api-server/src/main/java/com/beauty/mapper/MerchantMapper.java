package com.beauty.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.beauty.entity.Merchant;
import org.apache.ibatis.annotations.Mapper;

/**
 * 商户Mapper接口
 *
 * @author 后端开发团队
 * @version 1.0.0
 * <p>
 * 功能说明：
 * 继承BaseMapper，提供商户的CRUD操作
 * </p>
 */
@Mapper
public interface MerchantMapper extends BaseMapper<Merchant> {
}
