package com.example.demo.controller;

import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.PageResponse;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * 用户控制器类
 * 
 * 这个类负责处理所有与用户相关的HTTP请求
 * 它提供了RESTful API接口，支持完整的用户CRUD操作
 * 
 * 主要功能：
 * 1. 创建新用户
 * 2. 获取用户信息（单个、列表、条件查询）
 * 3. 更新用户信息
 * 4. 删除用户
 * 5. 用户统计信息
 * 
 * @RestController: 告诉Spring这是一个控制器类，所有方法都返回JSON数据
 * @RequestMapping("/api/users"): 设置这个控制器的基础路径为/api/users
 * @RequiredArgsConstructor: Lombok注解，自动生成包含所有final字段的构造函数
 * @CrossOrigin(origins = "*"): 允许跨域请求，生产环境中应该指定具体的域名
 */
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UserController {
    
    private final UserService userService;
    
    /**
     * 创建用户
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> createUser(@Valid @RequestBody User user) {
        try {
            User createdUser = userService.createUser(user);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "用户创建成功");
            response.put("data", createdUser);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (RuntimeException e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    /**
     * 获取所有用户
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "获取用户列表成功");
        response.put("data", users);
        response.put("total", users.size());
        return ResponseEntity.ok(response);
    }
    
    /**
     * 根据ID获取用户
     */
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getUserById(@PathVariable Long id) {
        Optional<User> user = userService.getUserById(id);
        if (user.isPresent()) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "获取用户信息成功");
            response.put("data", user.get());
            return ResponseEntity.ok(response);
        } else {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", "用户不存在，ID: " + id);
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * 根据用户名获取用户
     */
    @GetMapping("/username/{username}")
    public ResponseEntity<Map<String, Object>> getUserByUsername(@PathVariable String username) {
        Optional<User> user = userService.getUserByUsername(username);
        if (user.isPresent()) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "获取用户信息成功");
            response.put("data", user.get());
            return ResponseEntity.ok(response);
        } else {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", "用户不存在，用户名: " + username);
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * 更新用户信息
     */
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateUser(@PathVariable Long id, @Valid @RequestBody User userDetails) {
        try {
            User updatedUser = userService.updateUser(id, userDetails);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "用户信息更新成功");
            response.put("data", updatedUser);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    /**
     * 删除用户
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteUser(@PathVariable Long id) {
        try {
            userService.deleteUser(id);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "用户删除成功");
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    /**
     * 根据状态获取用户列表
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<Map<String, Object>> getUsersByStatus(@PathVariable User.UserStatus status) {
        List<User> users = userService.getUsersByStatus(status);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "根据状态获取用户列表成功");
        response.put("data", users);
        response.put("total", users.size());
        return ResponseEntity.ok(response);
    }
    
    /**
     * 搜索用户（根据用户名模糊查询）
     */
    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> searchUsers(@RequestParam String username) {
        List<User> users = userService.searchUsersByUsername(username);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "搜索用户成功");
        response.put("data", users);
        response.put("total", users.size());
        return ResponseEntity.ok(response);
    }
    
    /**
     * 根据年龄范围获取用户
     */
    @GetMapping("/age-range")
    public ResponseEntity<Map<String, Object>> getUsersByAgeRange(
            @RequestParam Integer minAge, 
            @RequestParam Integer maxAge) {
        List<User> users = userService.getUsersByAgeRange(minAge, maxAge);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "根据年龄范围获取用户成功");
        response.put("data", users);
        response.put("total", users.size());
        return ResponseEntity.ok(response);
    }
    
    /**
     * 获取用户统计信息
     */
    @GetMapping("/statistics")
    public ResponseEntity<Map<String, Object>> getUserStatistics() {
        Map<String, Object> statistics = new HashMap<>();
        statistics.put("totalUsers", userService.getTotalUserCount());
        statistics.put("activeUsers", userService.getUserCountByStatus(User.UserStatus.ACTIVE));
        statistics.put("inactiveUsers", userService.getUserCountByStatus(User.UserStatus.INACTIVE));
        statistics.put("suspendedUsers", userService.getUserCountByStatus(User.UserStatus.SUSPENDED));
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "获取用户统计信息成功");
        response.put("data", statistics);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 分页查询所有用户
     */
    @GetMapping("/page")
    public ResponseEntity<ApiResponse<PageResponse<User>>> getUsersWithPagination(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDirection) {
        
        PageResponse<User> pageResponse = userService.getUsersWithPagination(page, size, sortBy, sortDirection);
        return ResponseEntity.ok(ApiResponse.success(pageResponse, "分页查询用户成功"));
    }
    
    /**
     * 根据状态分页查询用户
     */
    @GetMapping("/page/status/{status}")
    public ResponseEntity<ApiResponse<PageResponse<User>>> getUsersByStatusWithPagination(
            @PathVariable User.UserStatus status,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDirection) {
        
        PageResponse<User> pageResponse = userService.getUsersByStatusWithPagination(
            status, page, size, sortBy, sortDirection);
        return ResponseEntity.ok(ApiResponse.success(pageResponse, "根据状态分页查询用户成功"));
    }
    
    /**
     * 根据用户名模糊搜索并分页
     */
    @GetMapping("/page/search")
    public ResponseEntity<ApiResponse<PageResponse<User>>> searchUsersWithPagination(
            @RequestParam String username,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDirection) {
        
        PageResponse<User> pageResponse = userService.searchUsersByUsernameWithPagination(
            username, page, size, sortBy, sortDirection);
        return ResponseEntity.ok(ApiResponse.success(pageResponse, "搜索用户成功"));
    }
    
    /**
     * 根据年龄范围分页查询用户
     */
    @GetMapping("/page/age-range")
    public ResponseEntity<ApiResponse<PageResponse<User>>> getUsersByAgeRangeWithPagination(
            @RequestParam Integer minAge,
            @RequestParam Integer maxAge,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDirection) {
        
        PageResponse<User> pageResponse = userService.getUsersByAgeRangeWithPagination(
            minAge, maxAge, page, size, sortBy, sortDirection);
        return ResponseEntity.ok(ApiResponse.success(pageResponse, "根据年龄范围分页查询用户成功"));
    }
}
