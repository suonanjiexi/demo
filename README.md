# User Service Demo

这是一个基于Spring Boot的RESTful API示例项目，实现了User实体的完整CRUD操作，包含以下特性：

## 功能特性

1. **完整的CRUD操作**：
   - 创建用户 (POST /api/users)
   - 获取用户详情 (GET /api/users/{id})
   - 获取所有用户 (GET /api/users)
   - 更新用户 (PUT /api/users/{id})
   - 删除用户 (DELETE /api/users/{id})

2. **统一响应格式**：
   - 所有API响应都遵循统一的格式：`{code, message, data, timestamp}`

3. **全面的异常处理**：
   - 全局异常处理器处理各种异常情况
   - 参数验证错误处理
   - 用户不存在异常处理
   - 系统内部错误处理

4. **进一步增强的高性能轻量级链路追踪框架**：
   - 为每个请求生成唯一的traceId和spanId
   - 在日志中输出链路追踪信息
   - 记录方法执行时间
   - 记录SQL执行和堆栈异常
   - 数据库操作追踪
   - 控制器、服务层、数据访问层全链路追踪
   - 自定义@Traceable注解支持
   - 异常堆栈完整追踪
   - HTTP请求/响应详细追踪
   - 性能监控和统计
   - 异步操作追踪支持
   - 定时性能报告
   - 高性能ThreadLocal实现
   - 轻量级追踪组件
   - 采样率控制
   - 上下文传播
   - 嵌套追踪支持
   - 指标收集与暴露
   - 健康检查
   - 事件驱动架构
   - 多种使用方式

## 技术栈

- Spring Boot 3.5.6
- Spring WebFlux (响应式编程)
- Spring Data R2DBC
- PostgreSQL数据库
- Lombok (简化代码)
- Logback + Logstash Encoder (日志处理)
- Spring AOP (面向切面编程)
- Spring Validation (参数验证)
- JUnit 5 (单元测试)
- Mockito (模拟框架)

## 项目结构

```
src/
├── main/
│   ├── java/
│   │   └── com/snjx/demo/
│   │       ├── DemoApplication.java (应用入口)
│   │       ├── entity/ (实体类)
│   │       ├── dto/ (数据传输对象)
│   │       ├── repository/ (数据访问层)
│   │       ├── service/ (业务逻辑层)
│   │       ├── controller/ (控制层)
│   │       ├── exception/ (异常处理)
│   │       └── config/ (配置类)
│   └── resources/
│       ├── application.yml (应用配置)
│       ├── logback-spring.xml (日志配置)
│       └── db/migration/ (数据库迁移脚本)
└── test/
    └── java/com/snjx/demo/
        ├── DemoApplicationTests.java (应用测试)
        ├── controller/ (控制层测试)
        └── service/ (服务层测试)
```

## API接口说明

### 1. 创建用户
```
POST /api/users
Content-Type: application/json

{
  "username": "testuser",
  "email": "test@example.com",
  "age": 25
}
```

### 2. 获取用户详情
```
GET /api/users/{id}
```

### 3. 获取所有用户
```
GET /api/users
```

### 4. 更新用户
```
PUT /api/users/{id}
Content-Type: application/json

{
  "username": "updateduser",
  "email": "updated@example.com",
  "age": 26
}
```

### 5. 删除用户
```
DELETE /api/users/{id}
```

### 6. 链路追踪演示
```
GET /api/trace/demo?input=test
GET /api/trace/async
```

### 7. 高性能链路追踪演示
```
GET /api/high-performance-trace/demo
GET /api/high-performance-trace/async
GET /api/high-performance-trace/context
```

### 8. 追踪指标
```
GET /api/trace/metrics
GET /api/trace/metrics/reset
```

### 9. 追踪健康检查
```
GET /api/trace/health
```

### 10. 增强的追踪演示
```
GET /api/enhanced-trace/annotation?input=test
GET /api/enhanced-trace/template?input=test
GET /api/enhanced-trace/builder?input=test
GET /api/enhanced-trace/scope?input=test
GET /api/enhanced-trace/nested?input=test
```

## 配置说明

在`application.yml`中配置了以下内容：
- 数据库连接信息
- 日志级别和格式
- 服务器端口
- 链路追踪配置（采样率、性能监控等）

日志配置文件`logback-spring.xml`中配置了：
- 控制台和文件两种输出方式
- JSON格式日志输出
- MDC信息包含在日志中
- 专门的追踪日志文件

## 链路追踪说明

本项目实现了进一步增强的高性能轻量级全链路追踪框架：

### 核心组件：
- **HighPerformanceTraceContext**: 高性能追踪上下文管理器（使用ThreadLocal和栈结构）
- **TraceContextStack**: 追踪上下文栈，支持嵌套追踪
- **LightweightSpan**: 轻量级追踪跨度实现
- **SpanBuilder**: 追踪跨度构建器，提供灵活的跨度创建方式
- **TraceScope**: 追踪范围，支持try-with-resources风格的追踪
- **TraceManager**: 追踪管理器，作为追踪功能的统一入口
- **HighPerformanceTraceTemplate**: 高性能追踪模板类
- **TraceWebFluxHandler**: WebFlux请求追踪处理器
- **TraceMetricsCollector**: 追踪指标收集器
- **TraceSampler**: 采样器
- **TraceEvent**: 追踪事件
- **TraceEventListener**: 追踪事件监听器

### 增强功能：
- **嵌套追踪支持**: 支持方法调用链中的嵌套追踪
- **指标收集**: 自动收集和暴露追踪指标
- **健康检查**: 提供追踪系统健康检查端点
- **事件驱动**: 通过Spring事件机制处理追踪事件
- **灵活API**: 提供多种使用方式（注解、模板、构建器、范围等）
- **自动配置**: 支持Spring Boot自动配置

### 使用方式：

1. **注解驱动**:
```java
@Traceable("business-operation")
public String performBusinessOperation() {
    // 业务逻辑
}
```

2. **模板方式**:
```java
String result = TraceManager.execute("custom-operation", () -> {
    // 业务逻辑
    return "result";
});
```

3. **构建器方式**:
```java
LightweightSpan span = TraceManager.spanBuilder("custom-operation")
        .withTag("key", "value")
        .build();
try (TraceScope scope = new TraceScope(span)) {
    // 业务逻辑
}
```

4. **范围方式**:
```java
try (TraceScope scope = TraceManager.createScope("custom-operation")) {
    // 业务逻辑
}
```

### 性能优化：
- 使用ThreadLocal和栈结构减少同步开销
- 轻量级对象设计减少内存占用
- 采样率控制减少性能开销
- 延迟初始化只在需要时创建追踪上下文

### 事件驱动：
- 通过Spring事件机制发布和监听追踪事件
- 支持跨度开始、完成、错误等事件类型

日志示例：
```
2023-04-05 12:00:00.000 [reactor-http-nio-2] INFO  [a1b2c3d4e5f6g7h8] [i9j0k1l2m3n4o5p6] c.s.d.c.UserController - Creating user with username: testuser
```

其中：
- `a1b2c3d4e5f6g7h8` 是traceId
- `i9j0k1l2m3n4o5p6` 是spanId

## 数据库迁移

项目使用Flyway进行数据库迁移，初始表结构定义在`src/main/resources/db/migration/V1__Create_user_table.sql`中。

## 测试

项目包含完整的单元测试和集成测试：
- Controller层测试：`UserControllerTest.java`
- Service层测试：`UserServiceTest.java`

运行测试：
```bash
./mvnw test
```

## 运行项目

1. 确保安装了Java 21和Maven
2. 配置PostgreSQL数据库连接信息
3. 运行应用：
   ```bash
   ./mvnw spring-boot:run
   ```

## 许可证

MIT License