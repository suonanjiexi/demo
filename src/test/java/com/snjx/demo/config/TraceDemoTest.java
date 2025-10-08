package com.snjx.demo.config;

import com.snjx.demo.DemoApplication;
import com.snjx.demo.dto.UserRequest;
import com.snjx.demo.entity.User;
import com.snjx.demo.service.UserService;
import org.junit.jupiter.api.Test;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest(classes = DemoApplication.class)
public class TraceDemoTest {

    @Autowired
    private UserService userService;

    @Test
    public void testTraceFunctionality() {
        // 设置测试环境的追踪ID
        MDC.put("traceId", "test-trace-id");
        MDC.put("spanId", "test-span-id");
        
        try {
            // 创建用户请求
            UserRequest userRequest = new UserRequest();
            userRequest.setUsername("traceTestUser");
            userRequest.setEmail("trace@test.com");
            userRequest.setAge(30);
            
            // 调用服务方法，这将触发链路追踪
            User user = userService.createUser(userRequest);
            
            // 验证用户创建成功
            assertNotNull(user.getId());
            assertNotNull(user.getUsername());
            
            System.out.println("Trace test completed successfully with user ID: " + user.getId());
        } finally {
            // 清理MDC
            MDC.clear();
        }
    }
}