package com.oolong.booking_system.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DebugEnv implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(DebugEnv.class);

    @org.springframework.beans.factory.annotation.Value("${spring.datasource.url}")
    private String url;

    @org.springframework.beans.factory.annotation.Value("${spring.datasource.username}")
    private String username;

    @org.springframework.beans.factory.annotation.Value("${spring.datasource.password}")
    private String password;

    @Override
    public void run(String... args) throws Exception {
        logger.info("DB URL: {}", url);
        logger.info("DB USER: {}", username);
        logger.info("DB PASS: {}", password);
    }
}
