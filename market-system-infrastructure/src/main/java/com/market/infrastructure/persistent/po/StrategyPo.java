package com.market.infrastructure.persistent.po;

import lombok.Data;

import java.util.Date;

/**
 * @Author: 王瑞来
 * @CreateTime: 2025-11-09 16:11:10
 * @Description: 抽奖策略
 * @Version: 1.0
 */

@Data
public class StrategyPo {

    /**
     * 主键
     */
    private Long id;

    /**
     * 策略ID
     */
    private Long strategyId;

    /**
     * 策略描述
     */
    private String strategyDesc;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 修改时间
     */
    private Date updateTime;
}
