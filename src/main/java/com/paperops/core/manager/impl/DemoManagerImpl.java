package com.paperops.core.manager.impl;

import com.paperops.core.entity.DemoEntity;
import com.paperops.core.manager.DemoManager;
import com.paperops.core.service.DemoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

/**
 * 示例 Manager 实现，演示编排层如何调用 Service 完成业务流程。
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DemoManagerImpl implements DemoManager {

  private final DemoService demoService;

  @Override
  public List<DemoEntity> queryDemoList(String name) {
    if (Objects.nonNull(name) && !name.isBlank()) {
      return demoService.listByName(name);
    }
    return demoService.list();
  }

  @Override
  public DemoEntity createDemo(String name) {
    DemoEntity entity = new DemoEntity();
    entity.setName(name);
    entity.setCreateTime(LocalDateTime.now());
    demoService.save(entity);
    log.info("created demo entity: {}", entity);
    return entity;
  }
}
