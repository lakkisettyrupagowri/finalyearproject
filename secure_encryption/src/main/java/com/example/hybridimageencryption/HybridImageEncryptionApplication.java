package com.example.hybridimageencryption;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

/**
 * Entry point of the migrated HybridImageEncryption application.
 *
 * <p>Original project: plain Java Servlets + JSP + JDBC (NetBeans / Ant).
 * Migrated project: Spring Boot 2.7.18 + Spring MVC + Spring Data JPA + JSP + MySQL 5.0.</p>
 *
 * <p>The class extends {@link SpringBootServletInitializer} so that the produced WAR can
 * also be deployed to an external servlet container in addition to running as an
 * executable WAR ({@code java -jar}).</p>
 */
@SpringBootApplication
@EnableConfigurationProperties(com.example.hybridimageencryption.config.AppCredentialsProperties.class)
public class HybridImageEncryptionApplication extends SpringBootServletInitializer {

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(HybridImageEncryptionApplication.class);
    }

    public static void main(String[] args) {
        SpringApplication.run(HybridImageEncryptionApplication.class, args);
    }
}
