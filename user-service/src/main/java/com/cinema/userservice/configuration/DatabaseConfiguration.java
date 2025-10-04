package com.cinema.userservice.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableJpaRepositories({
        "com.cinema.userservice.infrastructure.persistence.repository",
})
@EnableTransactionManagement
public class DatabaseConfiguration {
}
