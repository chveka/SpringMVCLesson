package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.web.config.PageableHandlerMethodArgumentResolverCustomizer;

@SpringBootApplication
public class App {
    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }

    @Bean
    public PageableHandlerMethodArgumentResolverCustomizer customizePageable() {
        return pageableResolver -> {
            pageableResolver.setMaxPageSize(777);
            pageableResolver.setOneIndexedParameters(true);
        };
    }
}