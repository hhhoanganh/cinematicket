package com.cinema.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class MvcConfig implements WebMvcConfigurer {
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Serve static images from external directory
        Path imageUploadDir = Paths.get("./cinema-images");
        String uploadPath = imageUploadDir.toFile().getAbsolutePath();
        
        registry.addResourceHandler("/cinema-images/**")
                .addResourceLocations("file:" + uploadPath + "/");
    }
}