package com.market.infrastructure.persistent.dao.mapper;

import com.market.infrastructure.persistent.po.StrategyRulePo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @Author: 王瑞来
 * @CreateTime: 2025-11-09 16:54:04
 * @Description: 抽奖策略规则Mybatis接口
 * @Version: 1.0
 */

@Mapper
public interface IStrategyRuleMapper{

    List<StrategyRulePo> queryStrategyRuleList();
}
