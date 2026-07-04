# paperops-core

基于 **JDK 26 + Spring Boot 4** 的通用后端脚手架。已剥离所有具体业务逻辑与真实数据源配置，仅保留常见的基础能力接口，可直接作为新项目的起点二次开发。

## 内置能力

- **Web / REST**：`spring-boot-starter-web`，附带 `DemoController` 演示 `controller -> manager -> service -> mapper` 的标准分层调用方式
- **多数据源动态切换**：`@DS` 注解 + `DataSourceHintAspect`（基于 ShardingSphere `HintManager`），在方法上标注即可路由到指定数据源
- **MyBatis-Plus**：通用 `MybatisPlusConfig`，支持接口方法 + XML 自定义 SQL 混合使用，内置分页插件
- **ShardingSphere**：`sharding.yml` 提供多数据源 / 分表配置示例
- **异步线程池**：`AsyncConfig` 提供 `@Async` 默认执行器与可按名注入的 `commonExecutor`
- **定时任务**：`ScheduleJob` 演示 `@EnableScheduling` + `@Scheduled`（cron 通过配置项控制，默认关闭）
- **服务注册与配置中心**：Nacos discovery / config（默认关闭，按需开启）
- **接口文档**：springdoc-openapi，访问 `/swagger-ui.html`
- **可观测性**：Spring Boot Actuator（默认暴露 `health`、`info`）
- **通用工具类**：`OkHttpSSLUtils`（带重试的 HTTP 客户端）、`SignUtils`（签名摘要）
- **日志**：`logback-spring.xml`，按 profile 区分控制台/文件输出策略

## 目录结构

```
src/main/java/com/paperops/core
├── PaperopsCoreApplication.java   # 启动类
├── annotation/DS.java             # 数据源切换注解
├── config/                        # 异步线程池 / 数据源切面 / MyBatis-Plus 配置
├── controller/                    # 示例 REST 接口
├── entity/                        # 示例实体
├── enums/DataSourceName.java      # 数据源枚举，需与 sharding.yml 保持一致
├── manager/                       # 业务编排层示例
├── mapper/                        # MyBatis-Plus Mapper 示例
├── schedule/ScheduleJob.java      # 定时任务示例
├── service/                       # Service 层示例
└── utils/                         # 通用工具类
```

`Demo*` 前缀的类（`DemoEntity`/`DemoMapper`/`DemoService`/`DemoManager`/`DemoController`）仅用于演示分层调用方式，接入真实业务时可直接删除并替换为业务代码。

## 快速开始

1. 按需修改 `src/main/resources/sharding.yml` 中的数据源连接信息（默认指向本地 `127.0.0.1:3306`）
2. 按需修改 `src/main/resources/bootstrap.yml` 中的服务名、端口、Nacos 地址
3. 启动应用：

```bash
mvn spring-boot:run
```

4. 访问接口文档：`http://localhost:8080/swagger-ui.html`

## 环境要求

- JDK 26
- Maven 3.9+
