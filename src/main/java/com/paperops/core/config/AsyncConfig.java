package com.paperops.core.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.AsyncConfigurer;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/**
 * 异步线程池通用配置。默认 {@code @Async} 执行器线程前缀为 {@code async-}，
 * 另提供一个可按名注入的 {@code commonExecutor} 供业务方按需使用，具体参数请根据实际业务量调整。
 */
@Configuration
public class AsyncConfig implements AsyncConfigurer {

  @Override
  public Executor getAsyncExecutor() {
    return buildExecutor("async-", 20, 50, 1000);
  }

  @Bean(name = "commonExecutor")
  public ThreadPoolTaskExecutor commonExecutor() {
    return buildExecutor("common-", 10, 20, 500);
  }

  private ThreadPoolTaskExecutor buildExecutor(
      String threadNamePrefix, int corePoolSize, int maxPoolSize, int queueCapacity) {
    ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
    executor.setCorePoolSize(corePoolSize);
    executor.setMaxPoolSize(maxPoolSize);
    executor.setQueueCapacity(queueCapacity);
    executor.setKeepAliveSeconds(60);
    executor.setThreadNamePrefix(threadNamePrefix);
    executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
    executor.setAwaitTerminationSeconds(60);
    executor.setWaitForTasksToCompleteOnShutdown(true);
    executor.initialize();
    return executor;
  }
}
