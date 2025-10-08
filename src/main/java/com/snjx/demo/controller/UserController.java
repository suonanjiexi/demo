package com.snjx.demo.controller;

import com.snjx.demo.config.Traceable;
import com.snjx.demo.dto.ApiResponse;
import com.snjx.demo.dto.UserRequest;
import com.snjx.demo.entity.User;
import com.snjx.demo.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Slf4j
public class UserController {
    private final UserService userService;

    @PostMapping
    @Traceable("create-user")
    public ApiResponse<User> createUser(@Valid @RequestBody UserRequest userRequest) {
        String traceId = MDC.get("traceId");
        String spanId = MDC.get("spanId");
        
        log.info("[{}] [{}] Received request to create user: {}", traceId, spanId, userRequest.getUsername());
        User user = userService.createUser(userRequest);
        log.info("[{}] [{}] Successfully created user with id: {}", traceId, spanId, user.getId());
        
        return ApiResponse.success("用户创建成功", user);
    }

    @GetMapping("/{id}")
    @Traceable("get-user-by-id")
    public ApiResponse<User> getUserById(@PathVariable Long id) {
        String traceId = MDC.get("traceId");
        String spanId = MDC.get("spanId");
        
        log.info("[{}] [{}] Received request to get user by id: {}", traceId, spanId, id);
        User user = userService.getUserById(id);
        log.info("[{}] [{}] Successfully retrieved user with username: {}", traceId, spanId, user.getUsername());
        
        return ApiResponse.success(user);
    }

    @GetMapping
    @Traceable("get-all-users")
    public ApiResponse<List<User>> getAllUsers() {
        String traceId = MDC.get("traceId");
        String spanId = MDC.get("spanId");
        
        log.info("[{}] [{}] Received request to get all users", traceId, spanId);
        List<User> users = userService.getAllUsers();
        log.info("[{}] [{}] Successfully retrieved {} users", traceId, spanId, users.size());
        
        return ApiResponse.success(users);
    }

    @PutMapping("/{id}")
    @Traceable("update-user")
    public ApiResponse<User> updateUser(@PathVariable Long id, @Valid @RequestBody UserRequest userRequest) {
        String traceId = MDC.get("traceId");
        String spanId = MDC.get("spanId");
        
        log.info("[{}] [{}] Received request to update user with id: {}", traceId, spanId, id);
        User user = userService.updateUser(id, userRequest);
        log.info("[{}] [{}] Successfully updated user with id: {}", traceId, spanId, user.getId());
        
        return ApiResponse.success("用户更新成功", user);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Traceable("delete-user")
    public ApiResponse<Void> deleteUser(@PathVariable Long id) {
        String traceId = MDC.get("traceId");
        String spanId = MDC.get("spanId");
        
        log.info("[{}] [{}] Received request to delete user with id: {}", traceId, spanId, id);
        userService.deleteUser(id);
        log.info("[{}] [{}] Successfully deleted user with id: {}", traceId, spanId, id);
        
        return ApiResponse.success("用户删除成功", null);
    }
}