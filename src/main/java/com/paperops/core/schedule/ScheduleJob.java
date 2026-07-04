package com.paperops.core.schedule;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * 示例定时任务，演示 {@link EnableScheduling} + {@link Scheduled} 的用法，
 * 接入真实业务时可删除或替换为具体的定时逻辑。
 */
@Slf4j
@Component
@EnableScheduling
public class ScheduleJob {

  /** 每分钟执行一次的示例任务，默认关闭，接入业务时按需启用 cron 表达式。 */
  @Scheduled(cron = "${schedule.demo.cron:-}")
  public void demoTask() {
    log.info("demoTask triggered at scheduled cron");
  }
}
