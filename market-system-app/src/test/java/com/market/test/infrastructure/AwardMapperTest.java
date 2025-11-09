package com.market.test.infrastructure;

import com.alibaba.fastjson2.JSON;
import com.market.infrastructure.persistent.dao.mapper.IAwardMapper;
import com.market.infrastructure.persistent.po.AwardPo;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Author: 王瑞来
 * @CreateTime: 2025-11-09 18:05:44
 * @Description: 奖品信息Mybatis接口测试
 * @Version: 1.0
 */

@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class AwardMapperTest {

    @Resource
    private IAwardMapper awardMapper;

    @Test
    public void test() {
        List<AwardPo> awardPos = awardMapper.queryAwardList();
        log.info("查询结果：{}", JSON.toJSONString(awardPos));
    }
}
