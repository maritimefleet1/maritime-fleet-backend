package com.maritime.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override   
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**") // Apply to all endpoints
                        .allowedOrigins("*") // ALLOW ALL ORIGINS
                        .allowedMethods("GET", "POST","PATCH", "PUT", "DELETE", "OPTIONS")
                        .allowedHeaders("*");
                // Note: .allowCredentials(true) cannot be used with "*"
            }
        };
    }
}