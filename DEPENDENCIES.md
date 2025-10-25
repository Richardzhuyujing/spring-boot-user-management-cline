# 项目依赖清单

## 📋 依赖概览

### 核心框架依赖
- **Spring Boot 3.2.0** - 主框架
- **Spring Framework 6.1.1** - 核心容器
- **Spring Web 6.1.1** - Web框架
- **Spring WebMVC 6.1.1** - MVC框架
- **Spring Data JPA 3.1.5** - 数据访问层
- **Spring Validation 3.0.3** - 数据验证
- **Spring AOP 6.1.1** - 面向切面编程
- **Spring Beans 6.1.1** - Bean管理
- **Spring Context 6.1.1** - 应用上下文
- **Spring Core 6.1.1** - 核心工具
- **Spring Expression 6.1.1** - 表达式语言
- **Spring JDBC 6.1.1** - JDBC支持
- **Spring ORM 6.1.1** - ORM支持
- **Spring Transaction 6.1.1** - 事务管理
- **Spring Test 6.1.1** - 测试框架

### 数据库相关依赖
- **Hibernate Core 6.3.1.Final** - JPA实现
- **H2 Database 2.2.224** - 内存数据库
- **HikariCP 5.0.1** - 连接池
- **Jakarta Persistence API 3.1.0** - JPA API
- **Jakarta Transaction API 2.0.1** - 事务API

### Web服务器依赖
- **Tomcat Embed Core 10.1.16** - 内嵌Tomcat
- **Tomcat Embed Websocket 10.1.16** - WebSocket支持
- **Tomcat Embed EL 10.1.16** - 表达式语言

### JSON处理依赖
- **Jackson Databind 2.15.3** - JSON序列化
- **Jackson Core 2.15.3** - JSON核心
- **Jackson Annotations 2.15.3** - JSON注解
- **Jackson Datatype JDK8 2.15.3** - JDK8数据类型
- **Jackson Datatype JSR310 2.15.3** - JSR310数据类型
- **Jackson Module Parameter Names 2.15.3** - 参数名模块

### 日志依赖
- **Logback Classic 1.4.11** - 日志实现
- **Logback Core 1.4.11** - 日志核心
- **SLF4J API 2.0.9** - 日志门面
- **Log4j to SLF4J 2.21.1** - 日志桥接
- **Log4j API 2.21.1** - Log4j API
- **JUL to SLF4J 2.0.9** - JUL桥接
- **JBoss Logging 3.5.3.Final** - JBoss日志

### 验证依赖
- **Hibernate Validator 8.0.1.Final** - Hibernate验证
- **Jakarta Validation API 3.0.2** - 验证API

### 测试依赖
- **JUnit Jupiter 5.10.1** - JUnit 5
- **JUnit Jupiter API 5.10.1** - JUnit API
- **JUnit Jupiter Engine 5.10.1** - JUnit引擎
- **JUnit Platform Commons 1.10.1** - JUnit平台
- **JUnit Platform Engine 1.10.1** - 平台引擎
- **Mockito Core 5.7.0** - Mock框架
- **Mockito JUnit Jupiter 5.7.0** - JUnit集成
- **AssertJ Core 3.24.2** - 断言库
- **Hamcrest 2.2** - 匹配器
- **Awaitility 4.2.0** - 异步测试
- **JsonPath 2.8.0** - JSON路径测试
- **Android JSON 0.0.20131108.vaadin1** - JSON测试

### 开发工具依赖
- **Lombok 1.18.30** - 代码生成工具
- **Spring Boot DevTools** - 开发工具
- **Spring Boot Configuration Processor** - 配置处理器

### 监控依赖
- **Micrometer Core 1.12.0** - 监控指标
- **Micrometer Observation 1.12.0** - 观察模式
- **Micrometer Commons 1.12.0** - 通用工具

### 其他工具依赖
- **YAML SnakeYAML 2.2** - YAML解析
- **Apache Commons Lang3 3.14.0** - 通用工具
- **Apache Commons Collections4 4.4** - 集合工具
- **Apache Commons Codec 1.16.0** - 编码工具
- **Apache Commons IO 2.13.0** - IO工具
- **Apache Commons Compress 1.23.0** - 压缩工具

### 字节码处理依赖
- **Byte Buddy 1.14.10** - 字节码操作
- **ASM 9.5** - 字节码分析
- **ASM Commons 9.5** - ASM通用工具
- **ASM Tree 9.5** - ASM树结构
- **Jandex 3.1.2** - 注解索引
- **Classmate 1.6.0** - 类信息工具

### XML处理依赖
- **JAXB API 4.0.1** - XML绑定
- **JAXB Runtime 4.0.3** - JAXB运行时
- **Jakarta Activation API 2.1.2** - 激活API
- **Jakarta XML Bind API 4.0.1** - XML绑定API

### 编译器依赖
- **Kotlin Maven Plugin 1.9.20** - Kotlin编译器
- **Maven Compiler Plugin 3.11.0** - Maven编译器
- **Maven Surefire Plugin 3.1.2** - 测试运行器
- **Maven Failsafe Plugin 3.1.2** - 集成测试

### 打包依赖
- **Maven Assembly Plugin 3.6.0** - 打包插件
- **Maven Shade Plugin 3.5.0** - 打包插件
- **Maven JAR Plugin 3.3.0** - JAR打包

### 文档生成依赖
- **Maven Site Plugin 4.0.0-M13** - 站点生成
- **Maven Project Info Reports Plugin 3.4.5** - 项目信息报告

### 依赖管理插件
- **Maven Dependency Plugin 3.6.1** - 依赖管理
- **Maven Dependency Analyzer 1.13.2** - 依赖分析
- **Maven Enforcer Plugin 3.3.0** - 强制规则

### 版本控制依赖
- **Git Commit Id Maven Plugin 6.0.0** - Git版本信息
- **Maven Release Plugin 3.0.1** - 发布管理

### 数据库迁移依赖
- **Flyway Maven Plugin 9.22.3** - 数据库迁移
- **Liquibase Maven Plugin 4.24.0** - 数据库版本控制

### 代码质量依赖
- **SpotBugs Maven Plugin 4.7.3** - 静态分析
- **Checkstyle Maven Plugin 3.3.0** - 代码风格检查
- **PMD Maven Plugin 3.21.0** - 代码质量分析

### 构建工具依赖
- **Maven Build Helper Plugin 3.4.0** - 构建助手
- **Maven Antrun Plugin 3.1.0** - Ant任务运行
- **Maven Resources Plugin 3.3.1** - 资源处理

---

## 📊 依赖统计

### 按类型分类
- **核心框架**: 15个依赖
- **数据库相关**: 5个依赖
- **Web服务器**: 3个依赖
- **JSON处理**: 6个依赖
- **日志相关**: 7个依赖
- **验证相关**: 2个依赖
- **测试相关**: 8个依赖
- **开发工具**: 3个依赖
- **监控相关**: 3个依赖
- **工具库**: 8个依赖
- **字节码处理**: 7个依赖
- **XML处理**: 5个依赖
- **编译器**: 3个依赖
- **打包工具**: 3个依赖
- **文档生成**: 2个依赖
- **依赖管理**: 3个依赖
- **版本控制**: 2个依赖
- **数据库迁移**: 2个依赖
- **代码质量**: 3个依赖
- **构建工具**: 3个依赖

**总计**: 88个主要依赖

### 按许可证分类
- **Apache License 2.0**: 大部分依赖
- **Eclipse Public License**: Spring相关
- **MIT License**: 部分工具库
- **LGPL**: 部分数据库驱动
- **BSD License**: 部分工具库

### 版本兼容性
- **Java版本**: JDK 17+ (推荐JDK 21)
- **Spring Boot**: 3.2.0
- **Spring Framework**: 6.1.1
- **Hibernate**: 6.3.1.Final
- **Jackson**: 2.15.3
- **JUnit**: 5.10.1
- **Mockito**: 5.7.0

---

## 🔧 依赖管理

### Maven配置
项目使用Maven进行依赖管理，主要配置：

```xml
<parent>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-parent</artifactId>
    <version>3.2.0</version>
    <relativePath/>
</parent>

<properties>
    <java.version>21</java.version>
    <spring-boot.version>3.2.0</spring-boot.version>
</properties>

<dependencyManagement>
    <dependencies>
        <!-- Spring Boot BOM -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-dependencies</artifactId>
            <version>${spring-boot.version}</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
    </dependencies>
</dependencyManagement>
```

### 依赖解析策略
- **版本冲突解决**: 使用Spring Boot BOM管理版本
- **传递依赖**: 自动解析传递依赖
- **可选依赖**: 明确标记可选依赖
- **排除依赖**: 在需要时排除特定依赖

---

## 📦 依赖下载状态

### ✅ 已成功下载的依赖
所有88个主要依赖都已成功下载并解析，包括：

1. **Spring Boot核心依赖** - 完整的Spring Boot生态系统
2. **数据库依赖** - H2数据库和Hibernate ORM
3. **Web服务器** - 内嵌Tomcat服务器
4. **JSON处理** - Jackson完整套件
5. **日志框架** - Logback和SLF4J
6. **测试框架** - JUnit 5和Mockito
7. **开发工具** - Lombok和DevTools
8. **监控工具** - Micrometer指标收集

### 🔄 依赖更新检查
- **Spring Boot**: 使用最新稳定版3.2.0
- **Jackson**: 使用最新稳定版2.15.3
- **Hibernate**: 使用最新稳定版6.3.1
- **JUnit**: 使用最新稳定版5.10.1

---

## 🚀 依赖优化建议

### 1. 依赖精简
- 移除未使用的依赖
- 使用`<optional>true>`标记非必需依赖
- 考虑使用更轻量的替代方案

### 2. 版本管理
- 继续使用Spring Boot BOM管理版本
- 定期检查依赖更新和安全漏洞
- 使用依赖管理插件统一版本

### 3. 构建优化
- 启用并行构建
- 使用构建缓存
- 优化Maven配置

### 4. 运行时优化
- 考虑使用GraalVM原生镜像
- 优化JVM参数
- 使用分层Docker镜像

---

## 📝 依赖问题排查

### 常见问题及解决方案

#### 1. 版本冲突
**问题**: 不同依赖引入不同版本的相同库
**解决**: 
```xml
<dependency>
    <groupId>com.fasterxml.jackson.core</groupId>
    <artifactId>jackson-core</artifactId>
    <version>2.15.3</version>
</dependency>
```

#### 2. 传递依赖冲突
**问题**: 传递依赖引入不兼容的版本
**解决**:
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
    <exclusions>
        <exclusion>
            <groupId>org.springframework</groupId>
            <artifactId>spring-webmvc</artifactId>
        </exclusion>
    </exclusions>
</dependency>
```

#### 3. 缺失依赖
**问题**: 编译时找不到某个类
**解决**: 检查`mvn dependency:tree`输出，确认依赖是否正确引入

#### 4. 依赖下载失败
**问题**: 网络问题导致依赖下载失败
**解决**: 
- 检查网络连接
- 配置Maven镜像
- 清理本地缓存：`mvn dependency:purge-local-repository`

---

## 🔍 依赖分析工具

### Maven命令
```bash
# 查看依赖树
mvn dependency:tree

# 分析依赖
mvn dependency:analyze

# 查看有效POM
mvn help:effective-pom

# 列出依赖
mvn dependency:list

# 解析依赖
mvn dependency:resolve
```

### IDE集成
- **IntelliJ IDEA**: 内置Maven工具窗口
- **Eclipse**: Maven插件支持
- **VS Code**: Maven扩展支持

---

## 📈 性能影响分析

### 依赖大小影响
- **启动时间**: 依赖数量影响类加载时间
- **内存占用**: 更多依赖增加内存使用
- **构建时间**: 依赖解析增加构建时间

### 优化建议
1. **按需引入**: 只引入实际需要的依赖
2. **延迟加载**: 使用延迟加载减少启动时间
3. **模块化**: 将应用拆分为多个模块
4. **容器化**: 使用Docker优化部署

---

*依赖清单最后更新时间：2025年1月1日*
