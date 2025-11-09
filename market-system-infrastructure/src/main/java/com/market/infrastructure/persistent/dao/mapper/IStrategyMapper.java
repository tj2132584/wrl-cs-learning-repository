package com.market.infrastructure.persistent.dao.mapper;

import com.market.infrastructure.persistent.po.StrategyPo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @Author: 王瑞来
 * @CreateTime: 2025-11-09 16:51:40
 * @Description: 策略信息Mybatis接口
 * @Version: 1.0
 */

@Mapper
public interface IStrategyMapper {

    List<StrategyPo> queryStrategyList();
}
