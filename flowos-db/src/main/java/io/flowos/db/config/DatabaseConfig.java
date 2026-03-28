package io.flowos.db.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.r2dbc.config.EnableR2dbcAuditing;
import org.springframework.data.r2dbc.repository.config.EnableR2dbcRepositories;

/**
 * R2DBC datasource configuration.
 * Full implementation in Session 2.
 */
@Configuration
@EnableR2dbcAuditing
@EnableR2dbcRepositories(basePackages = "io.flowos.db.repository")
public class DatabaseConfig {
    // R2DBC beans configured in Session 2
}
