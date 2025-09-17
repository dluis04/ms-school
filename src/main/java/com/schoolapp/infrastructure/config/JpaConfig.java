package com.schoolapp.infrastructure.config;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * JPA configuration for the application.
 */
@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(basePackages = "com.schoolapp.infrastructure.persistence.repository")
@EntityScan(basePackages = "com.schoolapp.domain.model")
public class JpaConfig {
} 