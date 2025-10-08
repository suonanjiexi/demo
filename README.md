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

4. **MDC链路追踪**：
   - 为每个请求生成唯一的traceId和spanId
   - 在日志中输出链路追踪信息
   - 记录方法执行时间
   - 记录SQL执行和堆栈异常
   - 数据库操作追踪
   - 控制器、服务层、数据访问层全链路追踪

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

## 配置说明

在`application.yml`中配置了以下内容：
- 数据库连接信息
- 日志级别和格式
- 服务器端口

日志配置文件`logback-spring.xml`中配置了：
- 控制台和文件两种输出方式
- JSON格式日志输出
- MDC信息包含在日志中
- 专门的追踪日志文件

## 链路追踪说明

本项目通过MDC实现了全链路追踪功能：
1. 每个请求进入时生成唯一的traceId和spanId
2. 在日志中输出这些追踪信息
3. 通过AOP记录方法执行时间
4. 追踪控制器层、服务层、数据访问层的调用
5. 记录SQL执行语句和执行时间
6. 记录异常堆栈信息
7. 请求结束时清理MDC信息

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