package com.beauty.dto;

import com.beauty.entity.BalanceLog;
import com.beauty.enums.BalanceType;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 余额变动日志视图对象
 * 用于API返回给前端的余额变动明细
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@Data
public class BalanceLogVO implements Serializable {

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
     * 变动金额（单位：元）
     */
    private BigDecimal amount;

    /**
     * 变动前余额（单位：元）
     */
    private BigDecimal balanceBefore;

    /**
     * 变动后余额（单位：元）
     */
    private BigDecimal balanceAfter;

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
     * @param log 余额变动日志实体
     * @return 余额变动日志视图对象
     */
    public static BalanceLogVO fromEntity(BalanceLog log) {
        if (log == null) {
            return null;
        }
        BalanceLogVO vo = new BalanceLogVO();
        vo.setId(log.getId());
        vo.setType(log.getType());
        vo.setTypeDesc(log.getTypeEnum() != null ? log.getTypeEnum().getDescription() : null);
        vo.setAmount(log.getAmount() != null ?
            new BigDecimal(log.getAmount()).divide(new BigDecimal(100)) : null);
        vo.setBalanceBefore(log.getBalanceBefore() != null ?
            new BigDecimal(log.getBalanceBefore()).divide(new BigDecimal(100)) : null);
        vo.setBalanceAfter(log.getBalanceAfter() != null ?
            new BigDecimal(log.getBalanceAfter()).divide(new BigDecimal(100)) : null);
        vo.setBusinessNo(log.getBusinessNo());
        vo.setDescription(log.getDescription());
        vo.setCreateTime(log.getCreateTime());
        return vo;
    }
}
