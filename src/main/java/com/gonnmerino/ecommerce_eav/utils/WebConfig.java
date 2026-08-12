package com.gonnmerino.ecommerce_eav.utils;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Paths;

@Configuration
public class WebConfig implements WebMvcConfigurer {

  @Override
  public void addResourceHandlers(ResourceHandlerRegistry registry) {
    String tempPath = Paths.get("uploads/tempFiles").toAbsolutePath().toUri().toString();
    registry.addResourceHandler("/uploads/tempFiles/**")
      .addResourceLocations(tempPath);

    String permPath = Paths.get("uploads/productsFiles").toAbsolutePath().toUri().toString();
    registry.addResourceHandler("/uploads/productsFiles/**")
      .addResourceLocations(permPath);
  }
}
