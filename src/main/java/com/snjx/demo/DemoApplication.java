package com.snjx.demo;

import com.snjx.demo.config.TraceConfiguration;
import com.snjx.demo.config.TraceManager;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.context.event.EventListener;
import org.springframework.context.event.ContextRefreshedEvent;

@SpringBootApplication
@EnableAspectJAutoProxy
@EnableScheduling
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}
	
	@EventListener
	public void handleContextRefresh(ContextRefreshedEvent event) {
		// 初始化追踪管理器
		TraceManager traceManager = TraceManager.getInstance();
		if (!traceManager.isInitialized()) {
			TraceConfiguration configuration = new TraceConfiguration();
			traceManager.initialize(configuration);
		}
	}
}