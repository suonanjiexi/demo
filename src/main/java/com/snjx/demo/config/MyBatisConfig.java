package com.snjx.demo.config;

import jakarta.annotation.PostConstruct;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MyBatisConfig {

    @Autowired
    private SqlSessionFactory sqlSessionFactory;

    @Autowired
    private SqlLoggingInterceptor sqlLoggingInterceptor;

    @PostConstruct
    public void addInterceptors() {
        // 添加我们的SQL日志拦截器
        sqlSessionFactory.getConfiguration().addInterceptor(sqlLoggingInterceptor);
    }
}