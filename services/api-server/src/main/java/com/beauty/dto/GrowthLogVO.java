package com.beauty.dto;

import com.beauty.entity.GrowthLog;
import com.beauty.enums.GrowthType;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 成长值变动日志视图对象
 * 用于API返回给前端的成长值变动明细
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class GrowthLogVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 日志ID
     */
    private Long id;

    /**
     * 变动类型
     */
    private Integer type;

    /**
     * 变动类型描述
     */
    private String typeDesc;

    /**
     * 变动成长值
     */
    private Long amount;

    /**
     * 变动前成长值
     */
    private Long growthBefore;

    /**
     * 变动后成长值
     */
    private Long growthAfter;

    /**
     * 关联业务单号
     */
    private String businessNo;

    /**
     * 变动描述
     */
    private String description;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 从实体转换到视图对象
     *
     * @param log 成长值变动日志实体
     * @return 成长值变动日志视图对象
     */
    public static GrowthLogVO fromEntity(GrowthLog log) {
        if (log == null) {
            return null;
        }
        GrowthLogVO vo = new GrowthLogVO();
        vo.setId(log.getId());
        vo.setType(log.getType());
        vo.setTypeDesc(log.getTypeEnum() != null ? log.getTypeEnum().getDescription() : null);
        vo.setAmount(log.getAmount());
        vo.setGrowthBefore(log.getGrowthBefore());
        vo.setGrowthAfter(log.getGrowthAfter());
        vo.setBusinessNo(log.getBusinessNo());
        vo.setDescription(log.getDescription());
        vo.setCreateTime(log.getCreateTime());
        return vo;
    }
}
