package com.snjx.demo.controller;

import com.snjx.demo.config.TraceUtils;
import com.snjx.demo.entity.User;
import com.snjx.demo.service.TracedUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/traced-users")
public class TracedUserController {
    
    @Autowired
    private TracedUserService tracedUserService;
    
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        return TraceUtils.trace("UserController.createUser", () -> {
            User createdUser = tracedUserService.createUser(user);
            return ResponseEntity.ok(createdUser);
        });
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return TraceUtils.trace("UserController.getUserById", () -> {
            Optional<User> userOptional = tracedUserService.getUserById(id);
            if (userOptional.isPresent()) {
                return ResponseEntity.ok(userOptional.get());
            } else {
                return ResponseEntity.notFound().build();
            }
        });
    }
    
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return TraceUtils.trace("UserController.getAllUsers", () -> {
            List<User> users = tracedUserService.getAllUsers();
            return ResponseEntity.ok(users);
        });
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User userDetails) {
        return TraceUtils.trace("UserController.updateUser", () -> {
            try {
                User updatedUser = tracedUserService.updateUser(id, userDetails);
                return ResponseEntity.ok(updatedUser);
            } catch (RuntimeException e) {
                return ResponseEntity.notFound().build();
            }
        });
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        return TraceUtils.trace("UserController.deleteUser", () -> {
            tracedUserService.deleteUser(id);
            return ResponseEntity.noContent().build();
        });
    }
    
    @GetMapping("/async/{id}")
    public CompletableFuture<ResponseEntity<User>> processUserAsync(@PathVariable Long id) {
        return tracedUserService.processUserAsync(id)
            .thenApply(user -> {
                if (user != null) {
                    return ResponseEntity.ok(user);
                } else {
                    return ResponseEntity.notFound().build();
                }
            });
    }
}