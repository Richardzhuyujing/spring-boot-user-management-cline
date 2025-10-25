package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * 用户实体类
 * 
 * 这个类定义了用户的数据结构，对应数据库中的users表
 * 使用JPA注解来映射数据库表和字段
 * 使用验证注解来确保数据的完整性
 */
@Entity                          // 告诉JPA这是一个实体类，对应数据库中的一张表
@Table(name = "users")          // 指定数据库表名为"users"
@Data                           // Lombok注解，自动生成getter、setter、toString等方法
@Builder                        // Lombok注解，支持builder模式创建对象
@NoArgsConstructor              // Lombok注解，自动生成无参构造函数
@AllArgsConstructor             // Lombok注解，自动生成全参构造函数
public class User {
    
    /**
     * 用户ID，主键字段
     */
    @Id                           // 标识这是主键
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // 主键生成策略：自增长
    private Long id;
    
    /**
     * 用户名
     * 必填字段，长度2-50字符，唯一
     */
    @NotBlank(message = "用户名不能为空")                    // 验证：不能为空
    @Size(min = 2, max = 50, message = "用户名长度必须在2-50个字符之间")  // 验证：长度限制
    @Column(name = "username", nullable = false, unique = true, length = 50)  // 数据库列配置
    private String username;
    
    /**
     * 邮箱地址
     * 必填字段，必须是有效邮箱格式，唯一
     */
    @NotBlank(message = "邮箱不能为空")                    // 验证：不能为空
    @Email(message = "邮箱格式不正确")                     // 验证：邮箱格式
    @Column(name = "email", nullable = false, unique = true, length = 100)   // 数据库列配置
    private String email;
    
    /**
     * 用户密码
     * 必填字段，至少6个字符
     */
    @NotBlank(message = "密码不能为空")                    // 验证：不能为空
    @Size(min = 6, message = "密码长度至少6个字符")         // 验证：最小长度
    @Column(name = "password", nullable = false)           // 数据库列配置
    private String password;
    
    /**
     * 用户真实姓名
     * 可选字段，最大长度100字符
     */
    @Column(name = "full_name", length = 100)             // 数据库列配置
    private String fullName;
    
    /**
     * 用户年龄
     * 可选字段
     */
    @Column(name = "age")                                  // 数据库列配置
    private Integer age;
    
    /**
     * 用户状态
     * 使用枚举类型，默认为ACTIVE状态
     */
    @Enumerated(EnumType.STRING)                           // 枚举以字符串形式存储在数据库中
    @Column(name = "status", nullable = false)             // 数据库列配置
    private UserStatus status = UserStatus.ACTIVE;           // 默认值为ACTIVE
    
    /**
     * 用户状态枚举
     * 定义了用户可能的三种状态
     */
    public enum UserStatus {
        ACTIVE,      // 活跃状态：用户可以正常使用系统
        INACTIVE,    // 非活跃状态：用户存在但暂时不能使用
        SUSPENDED    // 暂停状态：用户被管理员暂停使用
    }
}
