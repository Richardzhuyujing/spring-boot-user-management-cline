# Spring Boot Demo 项目

这是一个完整的Spring Boot用户管理系统示例，展示了Spring Boot的核心功能和最佳实践。

## 项目特性

- **Spring Boot 3.2.0** - 最新的Spring Boot版本
- **Spring Data JPA** - 数据访问层
- **H2 内存数据库** - 用于开发和测试
- **Spring Validation** - 数据验证
- **Lombok** - 简化代码
- **RESTful API** - 完整的CRUD操作
- **单元测试** - 使用JUnit 5和MockMvc

## 项目结构

```
src/
├── main/
│   ├── java/com/example/demo/
│   │   ├── DemoApplication.java          # 主应用类
│   │   ├── config/
│   │   │   └── DataInitializer.java       # 数据初始化
│   │   ├── controller/
│   │   │   └── UserController.java        # 用户控制器
│   │   ├── service/
│   │   │   └── UserService.java           # 用户服务层
│   │   ├── repository/
│   │   │   └── UserRepository.java        # 用户数据访问层
│   │   └── entity/
│   │       └── User.java                  # 用户实体类
│   └── resources/
│       └── application.yml                # 应用配置文件
└── test/
    └── java/com/example/demo/
        └── UserControllerTest.java        # 控制器测试
```

## 快速开始

### 前置要求

- Java 17 或更高版本
- Maven 3.6 或更高版本

### 运行应用

1. 克隆或下载项目到本地
2. 在项目根目录运行以下命令：

```bash
mvn clean install
mvn spring-boot:run
```

3. 应用将在 `http://localhost:8080` 启动

### 访问H2数据库控制台

访问 `http://localhost:8080/h2-console`

- JDBC URL: `jdbc:h2:mem:testdb`
- 用户名: `sa`
- 密码: `password`

## API 接口文档

### 基础URL
```
http://localhost:8080/api/users
```

### 用户管理接口

#### 1. 创建用户
```http
POST /api/users
Content-Type: application/json

{
    "username": "newuser",
    "email": "newuser@example.com",
    "password": "password123",
    "fullName": "新用户",
    "age": 25,
    "status": "ACTIVE"
}
```

#### 2. 获取所有用户
```http
GET /api/users
```

#### 3. 根据ID获取用户
```http
GET /api/users/{id}
```

#### 4. 根据用户名获取用户
```http
GET /api/users/username/{username}
```

#### 5. 更新用户信息
```http
PUT /api/users/{id}
Content-Type: application/json

{
    "username": "updateduser",
    "email": "updated@example.com",
    "fullName": "更新用户",
    "age": 30,
    "status": "ACTIVE"
}
```

#### 6. 删除用户
```http
DELETE /api/users/{id}
```

#### 7. 根据状态获取用户列表
```http
GET /api/users/status/{status}
```
状态值：`ACTIVE`, `INACTIVE`, `SUSPENDED`

#### 8. 搜索用户（用户名模糊查询）
```http
GET /api/users/search?username={keyword}
```

#### 9. 根据年龄范围获取用户
```http
GET /api/users/age-range?minAge=20&maxAge=30
```

#### 10. 获取用户统计信息
```http
GET /api/users/statistics
```

### 响应格式

所有API响应都采用统一的JSON格式：

```json
{
    "success": true,
    "message": "操作成功",
    "data": {
        // 具体数据
    },
    "total": 10  // 仅在列表接口中包含
}
```

## 示例数据

应用启动时会自动创建5个示例用户：

1. **admin** - admin@example.com (管理员)
2. **john** - john@example.com (张三)
3. **jane** - jane@example.com (李四)
4. **mike** - mike@example.com (王五 - 非活跃)
5. **sarah** - sarah@example.com (赵六 - 已暂停)

## 运行测试

```bash
mvn test
```

## 技术栈

- **Spring Boot 3.2.0** - 应用框架
- **Spring Web** - Web层
- **Spring Data JPA** - 数据访问
- **H2 Database** - 内存数据库
- **Spring Validation** - 数据验证
- **Lombok** - 代码简化
- **JUnit 5** - 单元测试
- **MockMvc** - Web层测试

## 配置说明

### 数据库配置
- 使用H2内存数据库
- 自动创建和删除表结构
- 启用SQL日志输出

### 日志配置
- 应用日志级别：DEBUG
- Hibernate SQL日志：TRACE
- 控制台和文件日志输出

### 管理端点
- 健康检查：`/actuator/health`
- 应用信息：`/actuator/info`
- 应用指标：`/actuator/metrics`

## 开发建议

1. **扩展功能**：可以添加用户认证和授权（Spring Security）
2. **数据库**：可以替换为MySQL、PostgreSQL等生产数据库
3. **缓存**：可以添加Redis缓存
4. **文档**：可以集成Swagger/OpenAPI文档
5. **监控**：可以集成Spring Boot Actuator和Micrometer

## 常见问题

### Q: 如何修改端口？
A: 在 `application.yml` 中修改 `server.port` 配置

### Q: 如何连接外部数据库？
A: 修改 `application.yml` 中的 `spring.datasource` 配置

### Q: 如何禁用H2控制台？
A: 在 `application.yml` 中设置 `spring.h2.console.enabled: false`

## 许可证

MIT License
