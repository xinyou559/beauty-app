package com.beauty.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.beauty.entity.MemberLevel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 会员等级Mapper接口
 * 提供会员等级数据的数据库访问操作
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Mapper
public interface MemberLevelMapper extends BaseMapper<MemberLevel> {

    /**
     * 查询所有启用的会员等级，按排序字段升序
     *
     * @return 启用的会员等级列表
     */
    @Select("SELECT * FROM member_level WHERE status = 1 AND deleted = 0 ORDER BY level_sort ASC")
    List<MemberLevel> selectAllEnabled();

    /**
     * 根据等级名称查询会员等级
     *
     * @param levelName 等级名称
     * @return 会员等级信息，不存在返回null
     */
    @Select("SELECT * FROM member_level WHERE level_name = #{levelName} AND deleted = 0 LIMIT 1")
    MemberLevel selectByLevelName(@Param("levelName") String levelName);

    /**
     * 查询最高等级的会员等级
     *
     * @return 最高等级的会员等级
     */
    @Select("SELECT * FROM member_level WHERE status = 1 AND deleted = 0 ORDER BY level_sort ASC LIMIT 1")
    MemberLevel selectLowestLevel();

    /**
     * 查询最低等级的会员等级
     *
     * @return 最低等级的会员等级
     */
    @Select("SELECT * FROM member_level WHERE status = 1 AND deleted = 0 ORDER BY level_sort DESC LIMIT 1")
    MemberLevel selectHighestLevel();
}
