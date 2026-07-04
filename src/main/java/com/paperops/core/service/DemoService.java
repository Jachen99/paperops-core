package com.paperops.core.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.paperops.core.entity.DemoEntity;

import java.util.List;

/**
 * 示例 Service，演示 MyBatis-Plus {@link IService} 通用 CRUD 能力的封装方式。
 */
public interface DemoService extends IService<DemoEntity> {

  /** 按名称查询，演示自定义查询方法的对外暴露方式。 */
  List<DemoEntity> listByName(String name);
}
