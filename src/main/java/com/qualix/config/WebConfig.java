package com.qualix.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;

import java.nio.file.Paths;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Value("${app.upload.dir:uploads/certificates}")
    private String uploadDir;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry reg) {
        // Serve uploaded certificate files
        String uploadPath = Paths.get(uploadDir).toAbsolutePath().getParent().toUri().toString();
        reg.addResourceHandler("/uploads/**")
           .addResourceLocations(uploadPath);

        // Serve classpath static assets
        reg.addResourceHandler("/**")
           .addResourceLocations("classpath:/static/")
           .setCachePeriod(3600);
    }
}
