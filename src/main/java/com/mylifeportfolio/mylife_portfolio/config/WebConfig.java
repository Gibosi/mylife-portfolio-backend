package com.mylifeportfolio.mylife_portfolio.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.File;

/**
 * Exposes everything saved by FileUploadService (profile photos, certificate
 * PDFs, asset documents, gallery media) at /uploads/** so the frontend can
 * actually load them (e.g. <img src="http://localhost:8080/uploads/profile/xyz.png">).
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Anchored the same way as FileUploadService.uploadRoot so served
        // files always match where they were actually saved.
        String uploadsPath = System.getProperty("user.dir") + File.separator + "uploads";
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:" + uploadsPath + File.separator);
    }
}
