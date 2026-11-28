package com.learningplatform.config;

import com.zaxxer.hikari.HikariDataSource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@Slf4j
public class DatabaseConfig {

    @Bean
    @Primary
    @ConfigurationProperties("spring.datasource")
    public DataSourceProperties dataSourceProperties() {
        return new DataSourceProperties();
    }

    @Bean
    @Primary
    @ConfigurationProperties("spring.datasource.hikari")
    public HikariDataSource dataSource(DataSourceProperties properties) {
        HikariDataSource dataSource = properties.initializeDataSourceBuilder().type(HikariDataSource.class).build();

        // Sanitize username (trim spaces and strip wrapping quotes)
        String user = dataSource.getUsername();
        if (user != null) {
            String sanitized = user.trim().replaceAll("^[\"']|[\"']$", "").trim();
            dataSource.setUsername(sanitized);
        }

        // Sanitize password (trim spaces and strip wrapping quotes)
        String pass = dataSource.getPassword();
        if (pass != null) {
            String sanitized = pass.trim().replaceAll("^[\"']|[\"']$", "");
            dataSource.setPassword(sanitized);
        }

        // Sanitize JDBC URL
        String url = dataSource.getJdbcUrl();
        if (url != null) {
            url = url.trim().replaceAll("^[\"']|[\"']$", "").trim();
            if (url.contains("tidbcloud.com") && !url.contains("sslMode") && !url.contains("useSSL")) {
                url = url + (url.contains("?") ? "&" : "?") + "useSSL=true&allowPublicKeyRetrieval=true";
            }
            dataSource.setJdbcUrl(url);
        }

        return dataSource;
    }
}
