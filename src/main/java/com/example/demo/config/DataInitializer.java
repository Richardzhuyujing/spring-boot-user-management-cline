package com.example.demo.config;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

/**
 * 数据初始化配置类
 * 
 * 这个类负责在应用启动时初始化一些示例数据
 * 主要用于演示和测试目的，在实际生产环境中应该移除或修改
 * 
 * 功能说明：
 * 1. 在应用启动时自动执行
 * 2. 清空现有数据（仅用于演示）
 * 3. 创建5个示例用户，包含不同的状态
 * 4. 在控制台输出初始化信息
 * 
 * @Configuration: 告诉Spring这是一个配置类
 * @RequiredArgsConstructor: Lombok注解，自动生成包含所有final字段的构造函数
 */
@Configuration
@RequiredArgsConstructor
public class DataInitializer {
    
    private final UserRepository userRepository;
    
    @Bean
    public CommandLineRunner initData() {
        return args -> {
            // 清空现有数据
            userRepository.deleteAll();
            
            // 创建示例用户
            User user1 = User.builder()
                    .username("admin")
                    .email("admin@example.com")
                    .password("admin123")
                    .fullName("系统管理员")
                    .age(30)
                    .status(User.UserStatus.ACTIVE)
                    .build();
            
            User user2 = User.builder()
                    .username("john")
                    .email("john@example.com")
                    .password("john123")
                    .fullName("张三")
                    .age(25)
                    .status(User.UserStatus.ACTIVE)
                    .build();
            
            User user3 = User.builder()
                    .username("jane")
                    .email("jane@example.com")
                    .password("jane123")
                    .fullName("李四")
                    .age(28)
                    .status(User.UserStatus.ACTIVE)
                    .build();
            
            User user4 = User.builder()
                    .username("mike")
                    .email("mike@example.com")
                    .password("mike123")
                    .fullName("王五")
                    .age(35)
                    .status(User.UserStatus.INACTIVE)
                    .build();
            
            User user5 = User.builder()
                    .username("sarah")
                    .email("sarah@example.com")
                    .password("sarah123")
                    .fullName("赵六")
                    .age(22)
                    .status(User.UserStatus.SUSPENDED)
                    .build();
            
            // 保存用户数据
            userRepository.saveAll(Arrays.asList(user1, user2, user3, user4, user5));
            
            System.out.println("=== 示例数据初始化完成 ===");
            System.out.println("创建了5个示例用户:");
            System.out.println("1. admin - admin@example.com (管理员)");
            System.out.println("2. john - john@example.com (张三)");
            System.out.println("3. jane - jane@example.com (李四)");
            System.out.println("4. mike - mike@example.com (王五 - 非活跃)");
            System.out.println("5. sarah - sarah@example.com (赵六 - 已暂停)");
            System.out.println("========================");
        };
    }
}
