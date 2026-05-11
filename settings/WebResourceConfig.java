package com.example.app.settings;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebResourceConfig implements WebMvcConfigurer {

    @Value("${qrcode.save.directory}")
    private String qrCodeDirectory;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String resourcePath = "file:" + qrCodeDirectory; // Concatena o caminho do diretório
        registry.addResourceHandler("/qrcodes/**")
                .addResourceLocations(resourcePath);
    }
}
