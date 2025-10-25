package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 分页响应封装类
 * 用于封装分页查询的结果数据
 * 
 * @param <T> 数据类型
 * @author Spring Boot Demo
 * @version 1.0
 * @since 2025-01-01
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PageResponse<T> {

    /**
     * 数据列表
     */
    private List<T> data;

    /**
     * 总记录数
     */
    private Long total;

    /**
     * 当前页码（从1开始）
     */
    private Integer page;

    /**
     * 每页大小
     */
    private Integer size;

    /**
     * 总页数
     */
    private Integer totalPages;

    /**
     * 是否第一页
     */
    private Boolean isFirst;

    /**
     * 是否最后一页
     */
    private Boolean isLast;

    /**
     * 是否有下一页
     */
    private Boolean hasNext;

    /**
     * 是否有上一页
     */
    private Boolean hasPrevious;

    /**
     * 创建分页响应
     * 
     * @param data 数据列表
     * @param total 总记录数
     * @param page 当前页码
     * @param size 每页大小
     * @param <T> 数据类型
     * @return 分页响应
     */
    public static <T> PageResponse<T> of(List<T> data, Long total, Integer page, Integer size) {
        // 计算总页数
        Integer totalPages = (int) Math.ceil((double) total / size);
        
        return PageResponse.<T>builder()
                .data(data)
                .total(total)
                .page(page)
                .size(size)
                .totalPages(totalPages)
                .isFirst(page == 1)
                .isLast(page >= totalPages)
                .hasNext(page < totalPages)
                .hasPrevious(page > 1)
                .build();
    }

    /**
     * 创建空分页响应
     * 
     * @param page 当前页码
     * @param size 每页大小
     * @param <T> 数据类型
     * @return 空分页响应
     */
    public static <T> PageResponse<T> empty(Integer page, Integer size) {
        return PageResponse.<T>builder()
                .data(List.of())
                .total(0L)
                .page(page)
                .size(size)
                .totalPages(0)
                .isFirst(true)
                .isLast(true)
                .hasNext(false)
                .hasPrevious(false)
                .build();
    }
}
