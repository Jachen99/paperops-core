package com.paperops.core.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.paperops.core.annotation.DS;
import com.paperops.core.entity.DemoEntity;
import com.paperops.core.enums.DataSourceName;
import com.paperops.core.mapper.DemoMapper;
import com.paperops.core.service.DemoService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 示例 Service 实现，演示 {@link DS} 注解在方法上指定数据源的用法。
 */
@Service
public class DemoServiceImpl extends ServiceImpl<DemoMapper, DemoEntity> implements DemoService {

  @Override
  @DS(DataSourceName.PRIMARY)
  public List<DemoEntity> listByName(String name) {
    return baseMapper.selectByName(name);
  }
}
