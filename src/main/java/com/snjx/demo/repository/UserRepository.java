package com.snjx.demo.repository;

import com.snjx.demo.config.HighPerformanceTraceContext;
import com.snjx.demo.config.Traceable;
import com.snjx.demo.entity.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
@Slf4j
public class UserRepository {
    // 模拟数据库存储
    private final ConcurrentHashMap<Long, User> userStorage = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Traceable("save-user-repository")
    public User save(User user) {
        String traceId = HighPerformanceTraceContext.getTraceId();
        String spanId = HighPerformanceTraceContext.getSpanId();
        
        log.info("[{}] [{}] Saving user with username: {}", traceId, spanId, user.getUsername());
        
        if (user.getId() == null) {
            user.setId(idGenerator.getAndIncrement());
            log.info("[{}] [{}] Generated new user ID: {}", traceId, spanId, user.getId());
        }
        
        userStorage.put(user.getId(), user);
        log.info("[{}] [{}] User saved successfully with ID: {}", traceId, spanId, user.getId());
        
        return user;
    }

    @Traceable("find-user-by-id-repository")
    public Optional<User> findById(Long id) {
        String traceId = HighPerformanceTraceContext.getTraceId();
        String spanId = HighPerformanceTraceContext.getSpanId();
        
        log.info("[{}] [{}] Finding user by ID: {}", traceId, spanId, id);
        User user = userStorage.get(id);
        
        if (user != null) {
            log.info("[{}] [{}] User found with username: {}", traceId, spanId, user.getUsername());
        } else {
            log.warn("[{}] [{}] User not found with ID: {}", traceId, spanId, id);
        }
        
        return Optional.ofNullable(user);
    }

    @Traceable("find-all-users-repository")
    public List<User> findAll() {
        String traceId = HighPerformanceTraceContext.getTraceId();
        String spanId = HighPerformanceTraceContext.getSpanId();
        
        log.info("[{}] [{}] Finding all users", traceId, spanId);
        List<User> users = new ArrayList<>(userStorage.values());
        log.info("[{}] [{}] Found {} users", traceId, spanId, users.size());
        
        return users;
    }

    @Traceable("delete-user-by-id-repository")
    public void deleteById(Long id) {
        String traceId = HighPerformanceTraceContext.getTraceId();
        String spanId = HighPerformanceTraceContext.getSpanId();
        
        log.info("[{}] [{}] Deleting user by ID: {}", traceId, spanId, id);
        User removedUser = userStorage.remove(id);
        
        if (removedUser != null) {
            log.info("[{}] [{}] User deleted successfully with username: {}", traceId, spanId, removedUser.getUsername());
        } else {
            log.warn("[{}] [{}] User not found for deletion with ID: {}", traceId, spanId, id);
        }
    }

    @Traceable("exists-user-by-id-repository")
    public boolean existsById(Long id) {
        String traceId = HighPerformanceTraceContext.getTraceId();
        String spanId = HighPerformanceTraceContext.getSpanId();
        
        log.info("[{}] [{}] Checking if user exists by ID: {}", traceId, spanId, id);
        boolean exists = userStorage.containsKey(id);
        log.info("[{}] [{}] User exists check result: {}", traceId, spanId, exists);
        
        return exists;
    }
}