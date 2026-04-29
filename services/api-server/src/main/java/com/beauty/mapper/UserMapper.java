package com.beauty.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.beauty.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 用户Mapper接口
 * 提供用户数据的数据库访问操作
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {

    /**
     * 根据OpenID查询用户
     *
     * @param openId 微信OpenID
     * @return 用户信息，不存在返回null
     */
    @Select("SELECT * FROM user WHERE open_id = #{openId} AND deleted = 0 LIMIT 1")
    User selectByOpenId(@Param("openId") String openId);

    /**
     * 根据手机号查询用户
     *
     * @param phone 手机号
     * @return 用户信息，不存在返回null
     */
    @Select("SELECT * FROM user WHERE phone = #{phone} AND deleted = 0 LIMIT 1")
    User selectByPhone(@Param("phone") String phone);

    /**
     * 根据推荐人ID统计推荐用户数量
     *
     * @param referrerId 推荐人用户ID
     * @return 推荐用户数量
     */
    @Select("SELECT COUNT(*) FROM user WHERE referrer_id = #{referrerId} AND deleted = 0")
    Long countByReferrerId(@Param("referrerId") Long referrerId);
}
