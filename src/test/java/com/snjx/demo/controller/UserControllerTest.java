package com.snjx.demo.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.snjx.demo.dto.UserRequest;
import com.snjx.demo.entity.User;
import com.snjx.demo.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@WebFluxTest(UserController.class)
@Import({UserService.class}) // 导入需要的组件
public class UserControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockBean
    private UserService userService;

    @Test
    public void testCreateUser() {
        UserRequest userRequest = new UserRequest();
        userRequest.setUsername("testuser");
        userRequest.setEmail("test@example.com");
        userRequest.setAge(25);

        User user = new User();
        user.setId(1L);
        user.setUsername("testuser");
        user.setEmail("test@example.com");
        user.setAge(25);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        when(userService.createUser(any(UserRequest.class))).thenReturn(user);

        webTestClient.post()
                .uri("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(userRequest)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.data.username").isEqualTo("testuser");

        verify(userService, times(1)).createUser(any(UserRequest.class));
    }

    @Test
    public void testGetUserById() {
        User user = new User();
        user.setId(1L);
        user.setUsername("testuser");
        user.setEmail("test@example.com");
        user.setAge(25);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        when(userService.getUserById(1L)).thenReturn(user);

        webTestClient.get()
                .uri("/api/users/1")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.data.username").isEqualTo("testuser");

        verify(userService, times(1)).getUserById(1L);
    }

    @Test
    public void testGetAllUsers() {
        User user1 = new User();
        user1.setId(1L);
        user1.setUsername("testuser1");
        user1.setEmail("test1@example.com");
        user1.setAge(25);
        user1.setCreatedAt(LocalDateTime.now());
        user1.setUpdatedAt(LocalDateTime.now());

        User user2 = new User();
        user2.setId(2L);
        user2.setUsername("testuser2");
        user2.setEmail("test2@example.com");
        user2.setAge(30);
        user2.setCreatedAt(LocalDateTime.now());
        user2.setUpdatedAt(LocalDateTime.now());

        when(userService.getAllUsers()).thenReturn(java.util.Arrays.asList(user1, user2));

        webTestClient.get()
                .uri("/api/users")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.data.length()").isEqualTo(2);

        verify(userService, times(1)).getAllUsers();
    }

    @Test
    public void testUpdateUser() {
        UserRequest userRequest = new UserRequest();
        userRequest.setUsername("updateduser");
        userRequest.setEmail("updated@example.com");
        userRequest.setAge(26);

        User user = new User();
        user.setId(1L);
        user.setUsername("updateduser");
        user.setEmail("updated@example.com");
        user.setAge(26);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        when(userService.updateUser(eq(1L), any(UserRequest.class))).thenReturn(user);

        webTestClient.put()
                .uri("/api/users/1")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(userRequest)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.data.username").isEqualTo("updateduser");

        verify(userService, times(1)).updateUser(eq(1L), any(UserRequest.class));
    }

    @Test
    public void testDeleteUser() {
        doNothing().when(userService).deleteUser(1L);

        webTestClient.delete()
                .uri("/api/users/1")
                .exchange()
                .expectStatus().isEqualTo(HttpStatus.NO_CONTENT);

        verify(userService, times(1)).deleteUser(1L);
    }
}