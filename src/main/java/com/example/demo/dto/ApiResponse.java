package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 统一API响应封装类
 * 所有API接口都返回此格式的响应，确保前端能够统一处理
 * 
 * @param <T> 响应数据的类型
 * @author Spring Boot Demo
 * @version 1.0
 * @since 2025-01-01
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    /**
     * 响应是否成功
     */
    private Boolean success;

    /**
     * 响应消息
     */
    private String message;

    /**
     * 响应数据
     */
    private T data;

    /**
     * 响应代码
     */
    private Integer code;

    /**
     * 响应时间戳
     */
    private LocalDateTime timestamp;

    /**
     * 创建成功响应
     * 
     * @param data 响应数据
     * @param <T> 数据类型
     * @return 成功响应
     */
    public static <T> ApiResponse<T> success(T data) {
        return ApiResponse.<T>builder()
                .success(true)
                .message("操作成功")
                .data(data)
                .code(200)
                .timestamp(LocalDateTime.now())
                .build();
    }

    /**
     * 创建成功响应（带自定义消息）
     * 
     * @param data 响应数据
     * @param message 自定义消息
     * @param <T> 数据类型
     * @return 成功响应
     */
    public static <T> ApiResponse<T> success(T data, String message) {
        return ApiResponse.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .code(200)
                .timestamp(LocalDateTime.now())
                .build();
    }

    /**
     * 创建成功响应（无数据）
     * 
     * @param message 响应消息
     * @return 成功响应
     */
    public static <T> ApiResponse<T> success(String message) {
        return ApiResponse.<T>builder()
                .success(true)
                .message(message)
                .code(200)
                .timestamp(LocalDateTime.now())
                .build();
    }

    /**
     * 创建失败响应
     * 
     * @param message 错误消息
     * @param code 错误代码
     * @param <T> 数据类型
     * @return 失败响应
     */
    public static <T> ApiResponse<T> error(String message, Integer code) {
        return ApiResponse.<T>builder()
                .success(false)
                .message(message)
                .code(code)
                .timestamp(LocalDateTime.now())
                .build();
    }

    /**
     * 创建失败响应（默认500错误码）
     * 
     * @param message 错误消息
     * @param <T> 数据类型
     * @return 失败响应
     */
    public static <T> ApiResponse<T> error(String message) {
        return error(message, 500);
    }

    /**
     * 创建失败响应（带数据）
     * 
     * @param message 错误消息
     * @param code 错误代码
     * @param data 错误详情数据
     * @param <T> 数据类型
     * @return 失败响应
     */
    public static <T> ApiResponse<T> error(String message, Integer code, T data) {
        return ApiResponse.<T>builder()
                .success(false)
                .message(message)
                .code(code)
                .data(data)
                .timestamp(LocalDateTime.now())
                .build();
    }

    /**
     * 创建分页响应
     * 
     * @param data 分页数据
     * @param total 总记录数
     * @param message 响应消息
     * @param <T> 数据类型
     * @return 分页响应
     */
    public static <T> ApiResponse<T> page(T data, Long total, String message) {
        return ApiResponse.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .code(200)
                .timestamp(LocalDateTime.now())
                .build();
    }
}
