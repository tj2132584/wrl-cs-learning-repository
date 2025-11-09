package com.market.infrastructure.persistent.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.market.infrastructure.persistent.po.AwardPo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @Author: 王瑞来
 * @CreateTime: 2025-11-09 16:50:10
 * @Description: 奖品信息Mybatis接口
 * @Version: 1.0
 */

@Mapper
public interface IAwardMapper{

    List<AwardPo> queryAwardList();
}
