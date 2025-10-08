package com.snjx.demo.service;

import com.snjx.demo.config.TraceUtils;
import com.snjx.demo.entity.User;
import com.snjx.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

/**
 * 带追踪的用户服务实现
 */
@Service
public class TracedUserService {
    
    @Autowired
    private UserRepository userRepository;
    
    /**
     * 创建用户（带追踪）
     */
    public User createUser(User user) {
        return TraceUtils.trace("UserService.createUser", () -> {
            User savedUser = userRepository.save(user);
            
            // 记录成功事件
            TraceUtils.traceChild("UserService.createUser.success", () -> {
                // 可以在这里添加更多业务逻辑
            });
            
            return savedUser;
        });
    }
    
    /**
     * 根据ID获取用户（带追踪）
     */
    public Optional<User> getUserById(Long id) {
        return TraceUtils.trace("UserService.getUserById", () -> {
            Optional<User> userOptional = userRepository.findById(id);
            
            if (userOptional.isPresent()) {
                TraceUtils.traceChild("UserService.getUserById.success", () -> {
                    // 可以在这里添加更多业务逻辑
                });
            } else {
                TraceUtils.traceChild("UserService.getUserById.notfound", () -> {
                    // 可以在这里添加错误处理逻辑
                });
            }
            
            return userOptional;
        });
    }
    
    /**
     * 获取所有用户（带追踪）
     */
    public List<User> getAllUsers() {
        return TraceUtils.trace("UserService.getAllUsers", () -> {
            List<User> users = userRepository.findAll();
            
            TraceUtils.traceChild("UserService.getAllUsers.complete", () -> {
                // 可以在这里添加更多业务逻辑
            });
            
            return users;
        });
    }
    
    /**
     * 更新用户（带追踪）
     */
    public User updateUser(Long id, User userDetails) {
        return TraceUtils.trace("UserService.updateUser", () -> {
            Optional<User> existingUserOptional = userRepository.findById(id);
            
            if (!existingUserOptional.isPresent()) {
                TraceUtils.traceChild("UserService.updateUser.notfound", () -> {
                    // 可以在这里添加错误处理逻辑
                });
                throw new RuntimeException("User not found with id: " + id);
            }
            
            User existingUser = existingUserOptional.get();
            existingUser.setUsername(userDetails.getUsername());
            existingUser.setEmail(userDetails.getEmail());
            User updatedUser = userRepository.save(existingUser);
            
            TraceUtils.traceChild("UserService.updateUser.success", () -> {
                // 可以在这里添加更多业务逻辑
            });
            
            return updatedUser;
        });
    }
    
    /**
     * 删除用户（带追踪）
     */
    public void deleteUser(Long id) {
        TraceUtils.trace("UserService.deleteUser", () -> {
            userRepository.deleteById(id);
            
            TraceUtils.traceChild("UserService.deleteUser.success", () -> {
                // 可以在这里添加更多业务逻辑
            });
        });
    }
    
    /**
     * 异步处理用户数据（带追踪）
     */
    public CompletableFuture<User> processUserAsync(Long id) {
        return TraceUtils.supplyAsync(() -> {
            return TraceUtils.trace("UserService.processUserAsync", () -> {
                // 模拟异步处理
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                
                // 获取用户数据
                Optional<User> userOptional = userRepository.findById(id);
                User user = userOptional.orElse(null);
                
                if (user != null) {
                    // 处理用户数据
                    user.setUsername(user.getUsername().toUpperCase());
                }
                
                return user;
            });
        });
    }
}