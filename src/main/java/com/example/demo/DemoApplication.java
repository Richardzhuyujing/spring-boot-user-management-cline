package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot应用程序的主入口类
 * 
 * @SpringBootApplication 是一个组合注解，包含了：
 * - @Configuration: 标识这是一个配置类
 * - @EnableAutoConfiguration: 启用Spring Boot的自动配置
 * - @ComponentScan: 自动扫描当前包及其子包中的组件
 */
@SpringBootApplication
public class DemoApplication {
    
    /**
     * Java程序的main方法，是应用程序的入口点
     * 
     * @param args 命令行参数数组
     */
    public static void main(String[] args) {
        // SpringApplication.run() 方法会启动Spring Boot应用
        // 第一个参数是主配置类的字节码对象
        // 第二个参数是命令行参数
        SpringApplication.run(DemoApplication.class, args);
    }
}
