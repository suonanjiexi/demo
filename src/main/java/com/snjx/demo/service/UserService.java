package com.snjx.demo.service;

import com.snjx.demo.config.HighPerformanceTraceContext;
import com.snjx.demo.config.Traceable;
import com.snjx.demo.entity.User;
import com.snjx.demo.dto.UserRequest;
import com.snjx.demo.exception.UserNotFoundException;
import com.snjx.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {
    private final UserRepository userRepository;

    @Traceable("create-user-service")
    public User createUser(UserRequest userRequest) {
        String traceId = HighPerformanceTraceContext.getTraceId();
        String spanId = HighPerformanceTraceContext.getSpanId();
        
        log.info("[{}] [{}] Creating user with username: {}", traceId, spanId, userRequest.getUsername());
        
        User user = new User();
        user.setUsername(userRequest.getUsername());
        user.setEmail(userRequest.getEmail());
        user.setAge(userRequest.getAge());
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        
        User savedUser = userRepository.save(user);
        log.info("[{}] [{}] User created successfully with id: {}", traceId, spanId, savedUser.getId());
        
        return savedUser;
    }

    @Traceable("get-user-by-id-service")
    public User getUserById(Long id) {
        String traceId = HighPerformanceTraceContext.getTraceId();
        String spanId = HighPerformanceTraceContext.getSpanId();
        
        log.info("[{}] [{}] Fetching user with id: {}", traceId, spanId, id);
        
        User user = userRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("[{}] [{}] User not found with id: {}", traceId, spanId, id);
                    return new UserNotFoundException(id);
                });
                
        log.info("[{}] [{}] User found with username: {}", traceId, spanId, user.getUsername());
        return user;
    }

    @Traceable("get-all-users-service")
    public List<User> getAllUsers() {
        String traceId = HighPerformanceTraceContext.getTraceId();
        String spanId = HighPerformanceTraceContext.getSpanId();
        
        log.info("[{}] [{}] Fetching all users", traceId, spanId);
        List<User> users = userRepository.findAll();
        log.info("[{}] [{}] Found {} users", traceId, spanId, users.size());
        
        return users;
    }

    @Traceable("update-user-service")
    public User updateUser(Long id, UserRequest userRequest) {
        String traceId = HighPerformanceTraceContext.getTraceId();
        String spanId = HighPerformanceTraceContext.getSpanId();
        
        log.info("[{}] [{}] Updating user with id: {}", traceId, spanId, id);
        
        User existingUser = getUserById(id);
        existingUser.setUsername(userRequest.getUsername());
        existingUser.setEmail(userRequest.getEmail());
        existingUser.setAge(userRequest.getAge());
        existingUser.setUpdatedAt(LocalDateTime.now());
        
        User updatedUser = userRepository.save(existingUser);
        log.info("[{}] [{}] User updated successfully with id: {}", traceId, spanId, updatedUser.getId());
        
        return updatedUser;
    }

    @Traceable("delete-user-service")
    public void deleteUser(Long id) {
        String traceId = HighPerformanceTraceContext.getTraceId();
        String spanId = HighPerformanceTraceContext.getSpanId();
        
        log.info("[{}] [{}] Deleting user with id: {}", traceId, spanId, id);
        
        if (!userRepository.existsById(id)) {
            log.warn("[{}] [{}] User not found with id: {}", traceId, spanId, id);
            throw new UserNotFoundException(id);
        }
        
        userRepository.deleteById(id);
        log.info("[{}] [{}] User deleted successfully with id: {}", traceId, spanId, id);
    }
}