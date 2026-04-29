package com.beauty.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.beauty.entity.Recommendation;
import org.apache.ibatis.annotations.Mapper;

/**
 * 推荐 Mapper接口
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Mapper
public interface RecommendationMapper extends BaseMapper<Recommendation> {
}
