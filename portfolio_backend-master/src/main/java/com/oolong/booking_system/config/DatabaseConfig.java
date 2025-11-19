package com.oolong.booking_system.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

@Configuration
public class DatabaseConfig {

    @Bean
    public JdbcTemplate JdbcTemplate(final DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }
}
