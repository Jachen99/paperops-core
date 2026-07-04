package com.paperops.core;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * PaperOps Core 脚手架启动类。
 *
 * <p>基于 JDK 26 + Spring Boot 4，内置多数据源动态切换、异步线程池、MyBatis-Plus、定时任务、
 * Nacos 服务发现/配置中心、OpenAPI 文档等通用能力，不包含任何具体业务逻辑，可作为新项目的起点。
 */
@SpringBootApplication
@EnableAsync
public class PaperopsCoreApplication {

    public static void main(String[] args) {
        SpringApplication.run(PaperopsCoreApplication.class, args);
    }
}
