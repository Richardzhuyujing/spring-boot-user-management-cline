# Spring Boot 用户管理系统技术文档

## 📋 目录
1. [项目概述](#项目概述)
2. [技术架构](#技术架构)
3. [核心功能](#核心功能)
4. [API接口文档](#api接口文档)
5. [数据库设计](#数据库设计)
6. [部署指南](#部署指南)
7. [开发指南](#开发指南)
8. [测试指南](#测试指南)
9. [性能优化](#性能优化)
10. [常见问题](#常见问题)

---

## 📖 项目概述

### 项目信息
- **项目名称**: Spring Boot 用户管理系统
- **版本**: 1.0.0
- **开发语言**: Java 21
- **框架版本**: Spring Boot 3.2.0
- **构建工具**: Maven 3.11.0

### 项目特点
- ✅ **现代化架构**: 采用Spring Boot 3.2.0最新版本
- ✅ **分层设计**: Controller-Service-Repository三层架构
- ✅ **RESTful API**: 标准的REST接口设计
- ✅ **数据验证**: 集成Spring Validation进行输入验证
- ✅ **数据库集成**: JPA + H2内存数据库
- ✅ **完整测试**: 单元测试 + 集成测试
- ✅ **详细注释**: 所有代码都有详细的中文注释

### 业务场景
本系统模拟一个简单的用户管理场景，包含：
- 用户注册和信息管理
- 用户状态管理（活跃、非活跃、暂停）
- 用户查询和搜索功能
- 统计信息展示

---

## 🏗️ 技术架构

### 系统架构图
```
┌─────────────────────────────────────────────────────────┐
│                   前端层 (Frontend)                │
├─────────────────────────────────────────────────────────┤
│                   控制层 (Controller)            │
├─────────────────────────────────────────────────────────┤
│                   业务层 (Service)                │
├─────────────────────────────────────────────────────────┤
│                 数据访问层 (Repository)           │
├─────────────────────────────────────────────────────────┤
│                   数据库层 (Database)               │
└─────────────────────────────────────────────────────────┘
```

### 技术栈详情

#### 后端框架
- **Spring Boot 3.2.0**
  - 自动配置管理
  - 内嵌Tomcat服务器
  - 生产就绪特性
  - 监控和管理端点

- **Spring Framework 6.1.1**
  - 依赖注入容器
  - AOP面向切面编程
  - 事务管理
  - MVC Web框架

#### 数据层技术
- **Spring Data JPA 3.1.5**
  - 简化数据访问
  - 基于规范的查询方法
  - 分页和排序支持
  - 审计功能

- **Hibernate 6.3.1.Final**
  - JPA实现提供商
  - ORM对象关系映射
  - HQL/JPQL查询语言
  - 二级缓存支持

- **H2 Database 2.2.224**
  - 内存数据库
  - 支持标准SQL
  - Web控制台
  - 文件持久化

#### Web技术
- **Spring Web 6.1.1**
  - RESTful Web服务
  - 请求响应处理
  - 异常处理机制
  - 内容协商

- **Spring WebMVC 6.1.1**
  - MVC架构模式
  - 视图解析器
  - 数据绑定
  - 消息转换器

#### 数据处理
- **Jackson 2.14.2**
  - JSON序列化/反序列化
  - 数据类型转换
  - 自定义序列化器
  - 视图处理

#### 验证框架
- **Spring Validation 3.0.3**
  - JSR-303/JSR-380验证
  - 注解驱动的验证
  - 自定义验证器
  - 国际化错误消息

#### 开发工具
- **Lombok 1.18.30**
  - 代码生成工具
  - 减少样板代码
  - 注解处理器
  - 构造器自动生成

#### 测试框架
- **JUnit 5.10.0**
  - 单元测试框架
  - 参数化测试
  - 测试套件
  - 断言机制

- **Mockito 5.6.0**
  - Mock对象框架
  - 行为验证
  - 存根验证
  - 参数捕获

- **Spring Test 6.1.1**
  - Spring集成测试
  - 测试上下文管理
  - Web层测试
  - 数据库测试

#### 构建工具
- **Maven 3.11.0**
  - 项目构建管理
  - 依赖管理
  - 生命周期管理
  - 插件生态系统

---

## 🎯 核心功能

### 用户管理功能

#### 1. 用户创建 (POST /api/users)
```java
// 请求示例
{
    "username": "newuser",
    "email": "newuser@example.com",
    "password": "password123",
    "fullName": "新用户",
    "age": 25,
    "status": "ACTIVE"
}

// 响应示例
{
    "id": 1,
    "username": "newuser",
    "email": "newuser@example.com",
    "fullName": "新用户",
    "age": 25,
    "status": "ACTIVE",
    "createdAt": "2025-01-01T00:00:00Z",
    "updatedAt": "2025-01-01T00:00:00Z"
}
```

**业务逻辑**:
- 用户名唯一性验证
- 邮箱唯一性验证
- 密码长度验证（最少6位）
- 邮箱格式验证
- 默认状态为ACTIVE

#### 2. 用户查询 (GET /api/users)
```java
// 响应示例
[
    {
        "id": 1,
        "username": "admin",
        "email": "admin@example.com",
        "fullName": "系统管理员",
        "age": 30,
        "status": "ACTIVE",
        "createdAt": "2025-01-01T00:00:00Z",
        "updatedAt": "2025-01-01T00:00:00Z"
    },
    // ... 更多用户
]
```

#### 3. 用户详情 (GET /api/users/{id})
```java
// 响应示例
{
    "id": 1,
    "username": "admin",
    "email": "admin@example.com",
    "fullName": "系统管理员",
    "age": 30,
    "status": "ACTIVE",
    "createdAt": "2025-01-01T00:00:00Z",
    "updatedAt": "2025-01-01T00:00:00Z"
}
```

#### 4. 用户更新 (PUT /api/users/{id})
```java
// 请求示例
{
    "username": "updateduser",
    "email": "updated@example.com",
    "fullName": "更新用户",
    "age": 26,
    "status": "INACTIVE"
}
```

**业务逻辑**:
- 用户存在性验证
- 用户名和邮箱唯一性验证
- 可选字段更新（密码可为空）
- 状态枚举验证

#### 5. 用户删除 (DELETE /api/users/{id})
```java
// 响应示例
{
    "message": "用户删除成功",
    "deletedUserId": 1
}
```

#### 6. 用户搜索 (GET /api/users/search)
```java
// 请求示例: GET /api/users/search?username=admin
// 响应示例
[
    {
        "id": 1,
        "username": "admin",
        "email": "admin@example.com",
        "fullName": "系统管理员",
        "age": 30,
        "status": "ACTIVE"
    }
]
```

#### 7. 统计信息 (GET /api/users/statistics)
```java
// 响应示例
{
    "totalUsers": 5,
    "activeUsers": 3,
    "inactiveUsers": 1,
    "suspendedUsers": 1,
    "averageAge": 28.0
}
```

### 数据验证规则

#### 用户实体验证
```java
@Entity
@Table(name = "users")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "用户名不能为空")
    @Size(min = 2, max = 50, message = "用户名长度必须在2-50个字符之间")
    @Column(name = "username", nullable = false, unique = true, length = 50)
    private String username;
    
    @NotBlank(message = "邮箱不能为空")
    @Email(message = "邮箱格式不正确")
    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;
    
    @NotBlank(message = "密码不能为空")
    @Size(min = 6, message = "密码长度至少6个字符")
    @Column(name = "password", nullable = false)
    private String password;
    
    @Column(name = "full_name", length = 100)
    private String fullName;
    
    @Column(name = "age")
    private Integer age;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private UserStatus status = UserStatus.ACTIVE;
    
    public enum UserStatus {
        ACTIVE,      // 活跃状态：用户可以正常使用系统
        INACTIVE,    // 非活跃状态：用户存在但暂时不能使用
        SUSPENDED    // 暂停状态：用户被管理员暂停使用
    }
}
```

---

## 📡 API接口文档

### 基础信息
- **Base URL**: `http://localhost:8080`
- **Content-Type**: `application/json`
- **字符编码**: `UTF-8`

### 接口列表

#### 1. 用户管理接口

| 方法 | 路径 | 描述 | 认证 |
|------|------|------|------|
| GET | `/api/users` | 获取所有用户列表 | 无 |
| GET | `/api/users/{id}` | 根据ID获取用户详情 | 无 |
| POST | `/api/users` | 创建新用户 | 无 |
| PUT | `/api/users/{id}` | 更新用户信息 | 无 |
| DELETE | `/api/users/{id}` | 删除用户 | 无 |
| GET | `/api/users/search` | 搜索用户 | 无 |
| GET | `/api/users/statistics` | 获取用户统计信息 | 无 |

#### 2. 健康检查接口

| 方法 | 路径 | 描述 |
|------|------|------|
| GET | `/actuator/health` | 应用健康状态 |

#### 3. 数据库控制台

| 路径 | 描述 |
|------|------|
| `/h2-console` | H2数据库Web控制台 |

### 请求/响应示例

#### 创建用户
```http
POST /api/users
Content-Type: application/json

{
    "username": "testuser",
    "email": "test@example.com",
    "password": "password123",
    "fullName": "测试用户",
    "age": 25,
    "status": "ACTIVE"
}
```

**成功响应 (201 Created)**:
```json
{
    "id": 6,
    "username": "testuser",
    "email": "test@example.com",
    "fullName": "测试用户",
    "age": 25,
    "status": "ACTIVE",
    "createdAt": "2025-01-01T00:00:00Z",
    "updatedAt": "2025-01-01T00:00:00Z"
}
```

**错误响应 (400 Bad Request)**:
```json
{
    "timestamp": "2025-01-01T00:00:00Z",
    "status": 400,
    "error": "Bad Request",
    "message": "用户名长度必须在2-50个字符之间",
    "path": "/api/users"
}
```

#### 获取用户列表
```http
GET /api/users
```

**成功响应 (200 OK)**:
```json
[
    {
        "id": 1,
        "username": "admin",
        "email": "admin@example.com",
        "fullName": "系统管理员",
        "age": 30,
        "status": "ACTIVE",
        "createdAt": "2025-01-01T00:00:00Z",
        "updatedAt": "2025-01-01T00:00:00Z"
    },
    {
        "id": 2,
        "username": "john",
        "email": "john@example.com",
        "fullName": "张三",
        "age": 25,
        "status": "ACTIVE",
        "createdAt": "2025-01-01T00:00:00Z",
        "updatedAt": "2025-01-01T00:00:00Z"
    }
]
```

### 错误码说明

| HTTP状态码 | 说明 | 示例 |
|------------|------|------|
| 200 | 请求成功 | 获取用户列表 |
| 201 | 创建成功 | 创建用户 |
| 400 | 请求参数错误 | 验证失败 |
| 404 | 资源不存在 | 用户不存在 |
| 500 | 服务器内部错误 | 系统异常 |

---

## 🗄️ 数据库设计

### 数据库表结构

#### users 表
```sql
CREATE TABLE users (
    id BIGINT GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100),
    age INTEGER,
    status VARCHAR(255) NOT NULL CHECK (status IN ('ACTIVE','INACTIVE','SUSPENDED')),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### 字段说明

| 字段名 | 数据类型 | 约束 | 说明 |
|--------|----------|------|------|
| id | BIGINT | 主键，自增 | 用户唯一标识 |
| username | VARCHAR(50) | NOT NULL, UNIQUE | 用户名，唯一 |
| email | VARCHAR(100) | NOT NULL, UNIQUE | 邮箱地址，唯一 |
| password | VARCHAR(255) | NOT NULL | 用户密码 |
| full_name | VARCHAR(100) | 可空 | 用户真实姓名 |
| age | INTEGER | 可空 | 用户年龄 |
| status | VARCHAR(255) | NOT NULL | 用户状态枚举 |
| created_at | TIMESTAMP | 默认当前时间 | 创建时间 |
| updated_at | TIMESTAMP | 默认当前时间 | 更新时间 |

### 索引设计
```sql
-- 唯一索引
CREATE UNIQUE INDEX idx_users_username ON users(username);
CREATE UNIQUE INDEX idx_users_email ON users(email);

-- 查询索引
CREATE INDEX idx_users_status ON users(status);
CREATE INDEX idx_users_age ON users(age);
CREATE INDEX idx_users_created_at ON users(created_at);
```

### 数据初始化
系统启动时自动插入5个示例用户：

1. **admin** - admin@example.com (管理员)
2. **john** - john@example.com (张三)
3. **jane** - jane@example.com (李四)
4. **mike** - mike@example.com (王五 - 非活跃)
5. **sarah** - sarah@example.com (赵六 - 已暂停)

---

## 🚀 部署指南

### 环境要求

#### 系统要求
- **操作系统**: Windows 10/11, macOS 10.15+, Linux (Ubuntu 18.04+)
- **Java版本**: JDK 17+ (推荐JDK 21)
- **内存**: 最少2GB RAM
- **磁盘空间**: 至少1GB可用空间

#### 软件要求
- **Maven**: 3.6.0+ (项目包含Maven Wrapper)
- **IDE**: IntelliJ IDEA 2023.1+ 或 Eclipse 2023-06+
- **浏览器**: Chrome 90+, Firefox 88+, Safari 14+

### 本地部署

#### 1. 使用启动脚本（推荐）
```bash
# Windows
start.bat

# Linux/macOS
chmod +x start.sh
./start.sh
```

#### 2. 使用Maven命令
```bash
# 编译项目
mvn clean compile

# 运行测试
mvn test

# 启动应用
mvn spring-boot:run
```

#### 3. 使用IDE运行
1. 在IntelliJ IDEA中打开项目
2. 等待依赖下载完成
3. 右键运行 `DemoApplication.java`
4. 选择 "Run 'DemoApplication.main()'"

### 生产环境部署

#### 1. 构建可执行JAR
```bash
mvn clean package -DskipTests
```

#### 2. 运行JAR文件
```bash
java -jar target/spring-boot-demo-1.0.0.jar
```

#### 3. 配置外部数据库
修改 `application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/userdb
    username: ${DB_USERNAME:root}
    password: ${DB_PASSWORD:password}
    driver-class-name: com.mysql.cj.jdbc.Driver
  jpa:
    hibernate:
      ddl-auto: update
      dialect: org.hibernate.dialect.MySQL8Dialect
```

---

## 💻 开发指南

### 项目结构说明
```
spring-boot-demo/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/demo/
│   │   │       ├── DemoApplication.java      # 主应用类
│   │   │       ├── config/
│   │   │       │   └── DataInitializer.java  # 数据初始化
│   │   │       ├── controller/
│   │   │       │   └── UserController.java # 用户控制器
│   │   │       ├── service/
│   │   │       │   └── UserService.java    # 用户服务层
│   │   │       ├── repository/
│   │   │       │   └── UserRepository.java # 用户数据访问层
│   │   │       └── entity/
│   │   │           └── User.java           # 用户实体类
│   │   └── resources/
│   │       └── application.yml           # 应用配置文件
│   └── test/
│       └── java/
│           └── com/example/demo/
│               └── UserControllerTest.java # 控制器测试
├── pom.xml                              # Maven配置文件
├── start.bat                            # Windows启动脚本
├── api-examples.http                     # API测试示例
└── README.md                             # 项目说明文档
```

### 开发环境配置

#### 1. IDE配置
**IntelliJ IDEA配置**:
1. 安装Lombok插件
2. 启用注解处理器
3. 设置编码为UTF-8
4. 配置Maven设置

#### 2. 代码规范
**命名规范**:
- 类名：大驼峰命名法 (PascalCase)
- 方法名：小驼峰命名法 (camelCase)
- 常量名：全大写下划线 (UPPER_SNAKE_CASE)
- 包名：全小写点分隔 (lower.case)

**注释规范**:
- 类注释：描述类的功能和用途
- 方法注释：描述方法的功能、参数、返回值
- 字段注释：描述字段的含义和约束
- 复杂逻辑：添加行内注释说明

#### 3. Git配置
```gitignore
# Maven
target/
.mvn/wrapper/maven-wrapper.properties

# IDE
.idea/
*.iml
*.ipr
*.iws

# OS
.DS_Store
Thumbs.db

# Logs
*.log
logs/
```

### 开发工作流

#### 1. 功能开发流程
1. **需求分析** - 明确功能需求和业务逻辑
2. **API设计** - 设计REST接口和请求响应格式
3. **数据库设计** - 设计表结构和关系
4. **编码实现** - 按照分层架构实现代码
5. **单元测试** - 编写测试用例验证功能
6. **集成测试** - 测试各层之间的协作
7. **API测试** - 使用Postman或curl测试接口

#### 2. 代码审查要点
- **代码规范** - 检查命名和格式
- **业务逻辑** - 验证业务规则实现
- **异常处理** - 确保异常被正确处理
- **性能考虑** - 避免N+1查询等问题
- **安全性** - 检查输入验证和权限控制

---

## 🧪 测试指南

### 测试策略

#### 1. 测试金字塔
```
        /\
       /  \
      /    \  E2E测试 (少，慢)
     /      \ 集成测试 (中，中)
    /________ \ 单元测试 (多，快)
```

#### 2. 测试覆盖率目标
- **单元测试**: 80%+ 代码覆盖率
- **集成测试**: 覆成测试覆盖主要业务流程
- **API测试**: 覆盖所有REST接口

### 单元测试

#### 1. Service层测试
```java
@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    
    @Mock
    private UserRepository userRepository;
    
    @InjectMocks
    private UserService userService;
    
    @Test
    void testCreateUser_Success() {
        // Given
        User user = User.builder()
                .username("testuser")
                .email("test@example.com")
                .password("password123")
                .fullName("测试用户")
                .age(25)
                .status(User.UserStatus.ACTIVE)
                .build();
        
        when(userRepository.existsByUsername("testuser")).thenReturn(false);
        when(userRepository.existsByEmail("test@example.com")).thenReturn(false);
        when(userRepository.save(any(User.class))).thenReturn(user);
        
        // When
        User result = userService.createUser(user);
        
        // Then
        assertThat(result).isNotNull();
        assertThat(result.getUsername()).isEqualTo("testuser");
        verify(userRepository).save(user);
    }
    
    @Test
    void testCreateUser_UsernameExists_ThrowsException() {
        // Given
        User user = User.builder()
                .username("existinguser")
                .email("test@example.com")
                .password("password123")
                .build();
        
        when(userRepository.existsByUsername("existinguser")).thenReturn(true);
        
        // When & Then
        assertThatThrownBy(() -> userService.createUser(user))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("用户名已存在: existinguser");
    }
}
```

#### 2. Controller层测试
```java
@WebMvcTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class UserControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private UserService userService;
    
    @Test
    void testGetAllUsers_Success() throws Exception {
        // Given
        List<User> users = Arrays.asList(
                User.builder().id(1L).username("user1").build(),
                User.builder().id(2L).username("user2").build()
        );
        
        when(userService.getAllUsers()).thenReturn(users);
        
        // When & Then
        mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].username", is("user1")));
    }
    
    @Test
    void testCreateUser_Success() throws Exception {
        // Given
        User user = User.builder()
                .username("newuser")
                .email("new@example.com")
                .password("password123")
                .build();
        
        when(userService.createUser(any(User.class))).thenReturn(user);
        
        // When & Then
        mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.username", is("newuser")));
    }
}
```

### 集成测试

#### 1. 数据库集成测试
```java
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class UserRepositoryIntegrationTest {
    
    @Autowired
    private UserRepository userRepository;
    
    @Test
    void testSaveAndFindUser() {
        // Given
        User user = User.builder()
                .username("testuser")
                .email("test@example.com")
                .password("password123")
                .build();
        
        // When
        User savedUser = userRepository.save(user);
        
        // Then
        Optional<User> foundUser = userRepository.findById(savedUser.getId());
        assertThat(foundUser).isPresent();
        assertThat(foundUser.get().getUsername()).isEqualTo("testuser");
    }
    
    @Test
    void testFindByUsername() {
        // Given
        User user = User.builder()
                .username("testuser")
                .email("test@example.com")
                .build();
        userRepository.save(user);
        
        // When
        Optional<User> foundUser = userRepository.findByUsername("testuser");
        
        // Then
        assertThat(foundUser).isPresent();
        assertThat(foundUser.get().getUsername()).isEqualTo("testuser");
    }
}
```

### API测试

#### 1. 使用HTTP文件测试
项目包含 `api-examples.http` 文件，可以直接在IDE中执行：

```http
### 获取所有用户
GET http://localhost:8080/api/users

### 创建用户
POST http://localhost:8080/api/users
Content-Type: application/json

{
    "username": "testuser",
    "email": "test@example.com",
    "password": "password123",
    "fullName": "测试用户",
    "age": 25,
    "status": "ACTIVE"
}

### 获取用户详情
GET http://localhost:8080/api/users/1

### 更新用户
PUT http://localhost:8080/api/users/1
Content-Type: application/json

{
    "username": "updateduser",
    "email": "updated@example.com",
    "fullName": "更新用户",
    "age": 26,
    "status": "INACTIVE"
}

### 删除用户
DELETE http://localhost:8080/api/users/1

### 搜索用户
GET http://localhost:8080/api/users/search?username=admin

### 获取统计信息
GET http://localhost:8080/api/users/statistics
```

#### 2. 使用Postman测试
1. 导入 `api-examples.http` 到Postman
2. 设置环境变量：`{{baseUrl}} = http://localhost:8080`
3. 执行各种API测试用例
4. 验证响应状态和数据格式

### 测试数据管理

#### 1. 测试数据隔离
- 使用 `@Transactional` 注解确保测试数据回滚
- 使用 `@DataJpaTest` 进行数据库测试
- 使用内存数据库进行集成测试

#### 2. 测试数据清理
```java
@AfterEach
void tearDown() {
    userRepository.deleteAll();
}
```

---

## ⚡ 性能优化

### 数据库优化

#### 1. 查询优化
```java
// 使用@Query优化复杂查询
@Query("SELECT u FROM User u WHERE u.status = :status ORDER BY u.createdAt DESC")
List<User> findActiveUsersOrderByCreatedAt(@Param("status") UserStatus status);

// 使用分页避免大量数据加载
Page<User> findAll(Pageable pageable);
```

#### 2. 索引优化
```sql
-- 为常用查询字段添加索引
CREATE INDEX idx_users_status_created ON users(status, created_at);
CREATE INDEX idx_users_username_status ON users(username, status);
```

#### 3. 连接池配置
```yaml
spring:
  datasource:
    hikari:
      maximum-pool-size: 20
      minimum-idle: 5
      idle-timeout: 300000
      connection-timeout: 20000
```

### 应用优化

#### 1. 缓存策略
```java
@Service
@CacheConfig(cacheNames = "users")
public class UserService {
    
    @Cacheable(key = "#id")
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }
    
    @CacheEvict(key = "#user.id")
    public User updateUser(Long id, User userDetails) {
        // 更新逻辑
    }
}
```

#### 2. 异步处理
```java
@Async
@Service
public class EmailService {
    
    @Async
    public CompletableFuture<Void> sendWelcomeEmail(User user) {
        // 异步发送邮件
        return CompletableFuture.completedFuture(null);
    }
}
```

### 监控指标

#### 1. 应用监控
```yaml
management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics,prometheus
  endpoint:
    health:
      show-details: always
```

#### 2. 性能监控
```java
@Component
public class PerformanceMonitor {
    
    @EventListener
    public void handleApplicationReady(ApplicationReadyEvent event) {
        // 应用启动完成，开始性能监控
    }
}
```

---

## ❓ 常见问题

### 1. 启动问题

#### 问题：应用启动失败
**症状**：
```
Error: Could not find or load main class com.example.demo.DemoApplication
```

**解决方案**：
1. 检查主类包名是否正确
2. 确认 `pom.xml` 中的 `mainClass` 配置
3. 清理并重新编译：`mvn clean compile`

#### 问题：端口冲突
**症状**：
```
Port 8080 is already in use
```

**解决方案**：
1. 修改 `application.yml` 中的端口配置
2. 查找占用端口的进程并终止
3. 使用命令行参数指定端口：`--server.port=8081`

#### 问题：数据库连接失败
**症状**：
```
Could not create connection to database server
```

**解决方案**：
1. 检查数据库服务是否启动
2. 验证连接URL和凭据
3. 检查网络连接和防火墙设置

### 2. 开发问题

#### 问题：热重载不工作
**解决方案**：
1. 添加Spring Boot DevTools依赖
2. 配置IDE自动编译
3. 确保静态资源路径正确

#### 问题：Lombok不生效
**解决方案**：
1. 安装Lombok插件
2. 启用注解处理器
3. 检查IDE设置中的Lombok配置

### 3. 测试问题

#### 问题：测试数据库连接
**解决方案**：
1. 使用 `@DataJpaTest` 注解
2. 配置测试专用的数据库
3. 确保测试数据隔离

#### 问题：Mock对象行为异常
**解决方案**：
1. 检查Mock配置是否正确
2. 验证方法调用参数
3. 使用 `verify()` 确认方法调用

### 4. 部署问题

#### 问题：内存不足
**解决方案**：
1. 调整JVM堆内存大小：`-Xmx2g`
2. 优化应用内存使用
3. 检查内存泄漏

#### 问题：依赖冲突
**解决方案**：
1. 使用 `mvn dependency:tree` 查看依赖树
2. 排除冲突的依赖
3. 使用 `<exclusions>` 排除传递依赖

### 5. API问题

#### 问题：CORS跨域
**解决方案**：
```java
@Configuration
public class WebConfig implements WebMvcConfigurer {
    
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins("*")
                .allowedMethods("*")
                .allowedHeaders("*");
    }
}
```

#### 问题：JSON序列化异常
**解决方案**：
1. 检查Jackson配置
2. 添加 `@JsonIgnore` 到敏感字段
3. 使用自定义序列化器

---

## 📚 参考资料

### 官方文档
- [Spring Boot Reference](https://docs.spring.io/spring-boot/docs/current/reference/htmlsingle/)
- [Spring Data JPA Reference](https://docs.spring.io/spring-data/jpa/docs/current/reference/html/)
- [Spring Web MVC Reference](https://docs.spring.io/spring-web/docs/current/reference/html/)
- [Spring Validation Reference](https://docs.spring.io/spring-validation/docs/current/reference/html/)

### 技术博客
- [Spring Boot Best Practices](https://spring.io/guides/tutorials/spring-boot)
- [Spring Data JPA Tutorial](https://spring.io/guides/tutorials/data/jpa)
- [Building RESTful Web Services](https://spring.io/guides/tutorials/rest)

### 书籍推荐
- 《Spring Boot实战》
- 《Spring微服务实战》
- 《Java核心技术》
- 《Effective Java》

### 在线课程
- [Spring Boot Quick Start](https://spring.io/guides/guides/spring-boot)
- [Building a RESTful Web Service](https://spring.io/guides/guides/rest/)

---

## 🎓 项目维护

### 版本管理
- 使用语义化版本控制
- 维护详细的CHANGELOG
- 定期发布稳定版本

### 代码质量
- 使用SonarQ进行代码质量检查
- 维持80%+的测试覆盖率
- 定期进行代码审查

### 安全更新
- 定期更新依赖版本
- 监控安全漏洞
- 及时应用安全补丁

---

## 📞 联系方式

### 技术支持
- **邮箱**: support@example.com
- **GitHub**: https://github.com/example/spring-boot-demo
- **文档**: https://docs.example.com/spring-boot-demo

### 贡献指南
1. Fork项目到个人仓库
2. 创建功能分支：`git checkout -b feature/new-feature`
3. 提交代码：`git commit -m "Add new feature"`
4. 推送分支：`git push origin feature/new-feature`
5. 创建Pull Request

---

*本文档最后更新时间：2025年1月1日*
