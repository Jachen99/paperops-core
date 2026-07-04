package com.paperops.core.controller;

import com.paperops.core.entity.DemoEntity;
import com.paperops.core.manager.DemoManager;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 示例 Controller，演示 controller -&gt; manager -&gt; service -&gt; mapper 的分层调用方式，
 * 接入真实业务时可删除并替换为业务接口。
 */
@RestController
@RequiredArgsConstructor
public class DemoController {

  private final DemoManager demoManager;

  @GetMapping("/api/demo")
  public List<DemoEntity> list(@RequestParam(required = false) String name) {
    return demoManager.queryDemoList(name);
  }

  @PostMapping("/api/demo")
  public DemoEntity create(@RequestParam String name) {
    return demoManager.createDemo(name);
  }
}
