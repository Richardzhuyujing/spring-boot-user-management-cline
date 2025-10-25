package com.example.demo.service;

import com.example.demo.dto.PageResponse;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * 用户业务逻辑层服务类
 * 
 * 这个类包含了所有与用户相关的业务逻辑处理
 * 它作为Controller和Repository之间的中间层，负责：
 * 1. 业务逻辑的处理和验证
 * 2. 事务的管理
 * 3. 异常的处理和转换
 * 
 * @Service: 告诉Spring这是一个业务逻辑层的组件
 * @RequiredArgsConstructor: Lombok注解，自动生成包含所有final字段的构造函数
 * @Transactional: 表示这个类中的所有方法都支持事务
 */
@Service
@RequiredArgsConstructor
@Transactional
public class UserService {
    
    private final UserRepository userRepository;
    
    /**
     * 创建用户
     */
    public User createUser(User user) {
        // 检查用户名是否已存在
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new RuntimeException("用户名已存在: " + user.getUsername());
        }
        
        // 检查邮箱是否已存在
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("邮箱已存在: " + user.getEmail());
        }
        
        return userRepository.save(user);
    }
    
    /**
     * 根据ID获取用户
     */
    @Transactional(readOnly = true)
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }
    
    /**
     * 根据用户名获取用户
     */
    @Transactional(readOnly = true)
    public Optional<User> getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }
    
    /**
     * 获取所有用户
     */
    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    /**
     * 更新用户信息
     */
    public User updateUser(Long id, User userDetails) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("用户不存在，ID: " + id));
        
        // 检查用户名是否被其他用户使用
        if (!user.getUsername().equals(userDetails.getUsername()) && 
            userRepository.existsByUsername(userDetails.getUsername())) {
            throw new RuntimeException("用户名已被使用: " + userDetails.getUsername());
        }
        
        // 检查邮箱是否被其他用户使用
        if (!user.getEmail().equals(userDetails.getEmail()) && 
            userRepository.existsByEmail(userDetails.getEmail())) {
            throw new RuntimeException("邮箱已被使用: " + userDetails.getEmail());
        }
        
        user.setUsername(userDetails.getUsername());
        user.setEmail(userDetails.getEmail());
        user.setFullName(userDetails.getFullName());
        user.setAge(userDetails.getAge());
        user.setStatus(userDetails.getStatus());
        
        if (userDetails.getPassword() != null && !userDetails.getPassword().trim().isEmpty()) {
            user.setPassword(userDetails.getPassword());
        }
        
        return userRepository.save(user);
    }
    
    /**
     * 删除用户
     */
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("用户不存在，ID: " + id);
        }
        userRepository.deleteById(id);
    }
    
    /**
     * 根据状态获取用户列表
     */
    @Transactional(readOnly = true)
    public List<User> getUsersByStatus(User.UserStatus status) {
        return userRepository.findByStatus(status);
    }
    
    /**
     * 根据用户名模糊搜索用户
     */
    @Transactional(readOnly = true)
    public List<User> searchUsersByUsername(String username) {
        return userRepository.findByUsernameContainingIgnoreCase(username);
    }
    
    /**
     * 根据年龄范围获取用户
     */
    @Transactional(readOnly = true)
    public List<User> getUsersByAgeRange(Integer minAge, Integer maxAge) {
        return userRepository.findByAgeBetween(minAge, maxAge);
    }
    
    /**
     * 统计用户总数
     */
    @Transactional(readOnly = true)
    public long getTotalUserCount() {
        return userRepository.count();
    }
    
    /**
     * 根据状态统计用户数量
     */
    @Transactional(readOnly = true)
    public long getUserCountByStatus(User.UserStatus status) {
        return userRepository.countByStatus(status);
    }
    
    /**
     * 分页查询所有用户
     * 
     * @param page 页码（从1开始）
     * @param size 每页大小
     * @param sortBy 排序字段
     * @param sortDirection 排序方向（ASC/DESC）
     * @return 分页用户数据
     */
    @Transactional(readOnly = true)
    public PageResponse<User> getUsersWithPagination(int page, int size, String sortBy, String sortDirection) {
        // 创建排序对象
        Sort.Direction direction = "desc".equalsIgnoreCase(sortDirection) ? 
            Sort.Direction.DESC : Sort.Direction.ASC;
        Sort sort = Sort.by(direction, sortBy);
        
        // 创建分页对象（页码从0开始，所以需要减1）
        Pageable pageable = PageRequest.of(page - 1, size, sort);
        Page<User> userPage = userRepository.findAll(pageable);
        
        return PageResponse.of(
            userPage.getContent(),
            userPage.getTotalElements(),
            page,
            size
        );
    }
    
    /**
     * 根据状态分页查询用户
     * 
     * @param status 用户状态
     * @param page 页码（从1开始）
     * @param size 每页大小
     * @param sortBy 排序字段
     * @param sortDirection 排序方向（ASC/DESC）
     * @return 分页用户数据
     */
    @Transactional(readOnly = true)
    public PageResponse<User> getUsersByStatusWithPagination(User.UserStatus status, int page, int size, 
                                                          String sortBy, String sortDirection) {
        Sort.Direction direction = "desc".equalsIgnoreCase(sortDirection) ? 
            Sort.Direction.DESC : Sort.Direction.ASC;
        Sort sort = Sort.by(direction, sortBy);
        Pageable pageable = PageRequest.of(page - 1, size, sort);
        
        Page<User> userPage = userRepository.findByStatus(status, pageable);
        
        return PageResponse.of(
            userPage.getContent(),
            userPage.getTotalElements(),
            page,
            size
        );
    }
    
    /**
     * 根据用户名模糊搜索并分页
     * 
     * @param username 用户名关键字
     * @param page 页码（从1开始）
     * @param size 每页大小
     * @param sortBy 排序字段
     * @param sortDirection 排序方向（ASC/DESC）
     * @return 分页用户数据
     */
    @Transactional(readOnly = true)
    public PageResponse<User> searchUsersByUsernameWithPagination(String username, int page, int size, 
                                                              String sortBy, String sortDirection) {
        Sort.Direction direction = "desc".equalsIgnoreCase(sortDirection) ? 
            Sort.Direction.DESC : Sort.Direction.ASC;
        Sort sort = Sort.by(direction, sortBy);
        Pageable pageable = PageRequest.of(page - 1, size, sort);
        
        Page<User> userPage = userRepository.findByUsernameContainingIgnoreCase(username, pageable);
        
        return PageResponse.of(
            userPage.getContent(),
            userPage.getTotalElements(),
            page,
            size
        );
    }
    
    /**
     * 根据年龄范围分页查询用户
     * 
     * @param minAge 最小年龄
     * @param maxAge 最大年龄
     * @param page 页码（从1开始）
     * @param size 每页大小
     * @param sortBy 排序字段
     * @param sortDirection 排序方向（ASC/DESC）
     * @return 分页用户数据
     */
    @Transactional(readOnly = true)
    public PageResponse<User> getUsersByAgeRangeWithPagination(Integer minAge, Integer maxAge, int page, int size,
                                                            String sortBy, String sortDirection) {
        Sort.Direction direction = "desc".equalsIgnoreCase(sortDirection) ? 
            Sort.Direction.DESC : Sort.Direction.ASC;
        Sort sort = Sort.by(direction, sortBy);
        Pageable pageable = PageRequest.of(page - 1, size, sort);
        
        Page<User> userPage = userRepository.findByAgeBetween(minAge, maxAge, pageable);
        
        return PageResponse.of(
            userPage.getContent(),
            userPage.getTotalElements(),
            page,
            size
        );
    }
}
