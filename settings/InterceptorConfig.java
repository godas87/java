package com.example.app.settings;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class InterceptorConfig implements WebMvcConfigurer {
    @Autowired
    private HeaderApplicationValidationInterceptor headerApplicationValidationInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(headerApplicationValidationInterceptor)
                .addPathPatterns("/parcelamento", "/parcelamento/**", "/parcelas", "/parcelas/**", "composicoes");
    }
}
