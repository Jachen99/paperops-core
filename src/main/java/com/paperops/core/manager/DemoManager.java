package com.paperops.core.manager;

import com.paperops.core.entity.DemoEntity;

import java.util.List;

/**
 * 示例 Manager，演示业务编排层的写法：组合一个或多个 Service，处理跨服务/跨数据源的业务流程。
 */
public interface DemoManager {

  List<DemoEntity> queryDemoList(String name);

  DemoEntity createDemo(String name);
}
