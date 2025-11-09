package com.market.infrastructure.persistent.dao.mapper;

import com.market.infrastructure.persistent.po.StrategyAwardPo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @Author: 王瑞来
 * @CreateTime: 2025-11-09 16:53:11
 * @Description: 抽奖策略明细Mybatis接口
 * @Version: 1.0
 */

@Mapper
public interface IStrategyAwardMapper{

    List<StrategyAwardPo> queryStrategyAwardList();
}
