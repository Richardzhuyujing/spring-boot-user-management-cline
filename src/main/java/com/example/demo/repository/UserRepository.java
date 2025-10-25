package com.example.demo.repository;

import com.example.demo.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 用户数据访问层接口
 * 
 * 这个接口继承自JpaRepository，提供了对User实体的数据库操作
 * Spring Data JPA会自动实现这个接口，我们只需要定义方法名即可
 * 
 * JpaRepository<User, Long> 的含义：
 * - User: 要操作的实体类型
 * - Long: 实体主键的类型
 * 
 * Spring Data JPA的方法命名规则：
 * - findByXxx: 根据Xxx字段查询
 * - countByXxx: 根据Xxx字段统计数量
 * - existsByXxx: 根据Xxx字段判断是否存在
 * - deleteByXxx: 根据Xxx字段删除
 */
@Repository  // 告诉Spring这是一个数据访问层的组件
public interface UserRepository extends JpaRepository<User, Long> {
    
    /**
     * 根据用户名查找用户
     */
    Optional<User> findByUsername(String username);
    
    /**
     * 根据邮箱查找用户
     */
    Optional<User> findByEmail(String email);
    
    /**
     * 根据用户状态查找用户列表
     */
    List<User> findByStatus(User.UserStatus status);
    
    /**
     * 根据用户名或邮箱查找用户
     */
    Optional<User> findByUsernameOrEmail(String username, String email);
    
    /**
     * 根据用户名模糊查询
     */
    List<User> findByUsernameContainingIgnoreCase(String username);
    
    /**
     * 根据年龄范围查找用户
     */
    @Query("SELECT u FROM User u WHERE u.age BETWEEN :minAge AND :maxAge")
    List<User> findByAgeBetween(@Param("minAge") Integer minAge, @Param("maxAge") Integer maxAge);
    
    /**
     * 统计指定状态的用户数量
     */
    long countByStatus(User.UserStatus status);
    
    /**
     * 检查用户名是否存在
     */
    boolean existsByUsername(String username);
    
    /**
     * 检查邮箱是否存在
     */
    boolean existsByEmail(String email);
    
    /**
     * 分页查询所有用户
     * 
     * @param pageable 分页参数
     * @return 分页用户数据
     */
    Page<User> findAll(Pageable pageable);
    
    /**
     * 根据用户状态分页查询用户
     * 
     * @param status 用户状态
     * @param pageable 分页参数
     * @return 分页用户数据
     */
    Page<User> findByStatus(User.UserStatus status, Pageable pageable);
    
    /**
     * 根据用户名模糊查询并分页
     * 
     * @param username 用户名关键字
     * @param pageable 分页参数
     * @return 分页用户数据
     */
    Page<User> findByUsernameContainingIgnoreCase(String username, Pageable pageable);
    
    /**
     * 根据全名模糊查询并分页
     * 
     * @param fullName 全名关键字
     * @param pageable 分页参数
     * @return 分页用户数据
     */
    Page<User> findByFullNameContainingIgnoreCase(String fullName, Pageable pageable);
    
    /**
     * 根据年龄范围分页查询用户
     * 
     * @param minAge 最小年龄
     * @param maxAge 最大年龄
     * @param pageable 分页参数
     * @return 分页用户数据
     */
    @Query("SELECT u FROM User u WHERE u.age BETWEEN :minAge AND :maxAge")
    Page<User> findByAgeBetween(@Param("minAge") Integer minAge, 
                                @Param("maxAge") Integer maxAge, 
                                Pageable pageable);
    
    /**
     * 根据状态和年龄范围分页查询用户
     * 
     * @param status 用户状态
     * @param minAge 最小年龄
     * @param maxAge 最大年龄
     * @param pageable 分页参数
     * @return 分页用户数据
     */
    @Query("SELECT u FROM User u WHERE u.status = :status AND u.age BETWEEN :minAge AND :maxAge")
    Page<User> findByStatusAndAgeBetween(@Param("status") User.UserStatus status,
                                         @Param("minAge") Integer minAge,
                                         @Param("maxAge") Integer maxAge,
                                         Pageable pageable);
}
