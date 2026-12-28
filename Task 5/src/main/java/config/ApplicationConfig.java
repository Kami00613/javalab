package config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;

import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

@Configuration
@ComponentScan("course")
@PropertySource("classpath:application.properties")
public class ApplicationConfig {

    @Bean
    public HikariDataSource dataSource(Environment env) {
        HikariConfig config = new HikariConfig();

        config.setJdbcUrl(
                env.getRequiredProperty("db.url")
        );

        config.setUsername(
                env.getRequiredProperty("db.username")
        );

        config.setPassword(
                env.getRequiredProperty("db.password")
        );

        config.setDriverClassName(
                env.getRequiredProperty("db.driver-class-name")
        );

        config.setMaximumPoolSize(
                env.getRequiredProperty(
                        "db.hikari.max-pool-size", Integer.class
                )
        );

        return new HikariDataSource(config);
    }

    @Bean
    public JdbcTemplate jdbcTemplate(DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }
}