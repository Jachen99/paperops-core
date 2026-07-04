package com.paperops.core.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.paperops.core.entity.DemoEntity;

import java.util.List;

/**
 * 示例 Mapper，演示 MyBatis-Plus {@link BaseMapper} 与自定义 XML SQL 共存的用法。
 */
public interface DemoMapper extends BaseMapper<DemoEntity> {

  /** 示例自定义查询，对应 {@code mapper/DemoMapper.xml} 中的同名语句。 */
  List<DemoEntity> selectByName(String name);
}
