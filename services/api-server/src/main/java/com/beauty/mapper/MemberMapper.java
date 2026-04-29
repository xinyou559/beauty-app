package com.beauty.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.beauty.entity.Member;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 会员Mapper接口
 * 提供会员数据的数据库访问操作
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Mapper
public interface MemberMapper extends BaseMapper<Member> {

    /**
     * 根据用户ID查询会员信息
     *
     * @param userId 用户ID
     * @return 会员信息，不存在返回null
     */
    @Select("SELECT * FROM member WHERE user_id = #{userId} AND deleted = 0 LIMIT 1")
    Member selectByUserId(@Param("userId") Long userId);
}
