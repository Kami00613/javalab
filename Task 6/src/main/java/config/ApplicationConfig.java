package config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import jakarta.persistence.EntityManagerFactory;

import org.springframework.context.annotation.*;
import org.springframework.core.env.Environment;

import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;

import org.springframework.transaction.TransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.Properties;

@Configuration
@ComponentScan("course")
@PropertySource("classpath:application.properties")
@EnableTransactionManagement
public class ApplicationConfig {

    @Bean
    public DataSource dataSource(Environment env) {

        HikariConfig config = new HikariConfig();

        config.setJdbcUrl(env.getRequiredProperty("db.url"));
        config.setUsername(env.getRequiredProperty("db.username"));
        config.setPassword(env.getRequiredProperty("db.password"));

        config.setDriverClassName(
                env.getRequiredProperty("db.driver-class-name")
        );

        config.setMaximumPoolSize(
                env.getRequiredProperty(
                        "db.hikari.max-pool-size",
                        Integer.class
                )
        );

        return new HikariDataSource(config);
    }

    @Bean
    public LocalContainerEntityManagerFactoryBean entityManagerFactory(
            DataSource dataSource,
            Environment env
    ) {

        LocalContainerEntityManagerFactoryBean factory =
                new LocalContainerEntityManagerFactoryBean();

        factory.setDataSource(dataSource);
        factory.setPackagesToScan("course.internal.domain");
        factory.setJpaVendorAdapter(new HibernateJpaVendorAdapter());

        Properties properties = new Properties();

        properties.setProperty(
                "hibernate.hbm2ddl.auto",
                env.getRequiredProperty("hibernate.hbm2ddl.auto")
        );

        properties.setProperty(
                "hibernate.show_sql",
                env.getRequiredProperty("hibernate.show_sql")
        );

        properties.setProperty(
                "hibernate.format_sql",
                env.getRequiredProperty("hibernate.format_sql")
        );

        factory.setJpaProperties(properties);

        return factory;
    }

    @Bean
    public TransactionManager transactionManager(
            EntityManagerFactory entityManagerFactory
    ) {
        return new JpaTransactionManager(entityManagerFactory);
    }
}