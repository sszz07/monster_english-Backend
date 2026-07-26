package com.english.server;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.web.config.EnableSpringDataWebSupport;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@EnableSpringDataWebSupport
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Value("${file.upload-dir}")
    private String uploadDir;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        // 이미지 파일 경로 설정
        String externalPath = "file:///" + uploadDir + "/images/";
        String internalPath = "classpath:/static/images/";

        registry.addResourceHandler("/images/**")
                // 외부 업로드 폴더, 프로젝트 내부 static 폴더
                .addResourceLocations(externalPath, internalPath);

        registry.addResourceHandler("/api/images/**")
                .addResourceLocations(externalPath);
    }
}
