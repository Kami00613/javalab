package config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;

import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;

@Configuration
@ComponentScan("course")
@PropertySource("classpath:application.properties")
public class ApplicationConfig {

    @Bean
    public DataSource dataSource(Environment env) {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();

        dataSource.setUrl(
            env.getProperty("db.url")
        );

        dataSource.setUsername(
                env.getRequiredProperty("db.username")
        );

        dataSource.setPassword(
                env.getRequiredProperty("db.password")
        );

        dataSource.setDriverClassName(
                env.getRequiredProperty("db.driver-class-name")
        );

        return dataSource;
    }

    @Bean
    public JdbcTemplate jdbcTemplate(DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }
}
