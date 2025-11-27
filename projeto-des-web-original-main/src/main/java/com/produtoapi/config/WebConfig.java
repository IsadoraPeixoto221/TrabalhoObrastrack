package com.produtoapi.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.resource.PathResourceResolver;

import java.io.File;
import java.io.IOException;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Primeiro tenta encontrar a pasta webapp no projeto atual (para desenvolvimento no IntelliJ)
        String userDir = System.getProperty("user.dir");
        String webappPath = userDir + File.separator + "src" + File.separator + "main" + File.separator + "webapp";
        File webappDir = new File(webappPath);
        
        if (webappDir.exists() && webappDir.isDirectory()) {
            // Serve arquivos estáticos da pasta webapp usando caminho absoluto
            String normalizedPath = webappPath.replace("\\", "/");
            if (!normalizedPath.endsWith("/")) {
                normalizedPath += "/";
            }
            registry.addResourceHandler("/**")
                    .addResourceLocations("file:" + normalizedPath)
                    .resourceChain(true)
                    .addResolver(new PathResourceResolver() {
                        @Override
                        protected Resource getResource(String resourcePath, Resource location) throws IOException {
                            Resource requestedResource = location.createRelative(resourcePath);
                            return requestedResource.exists() && requestedResource.isReadable() 
                                ? requestedResource 
                                : null;
                        }
                    });
        } else {
            // Fallback: tenta classpath (resources/static - onde o Maven copia durante o build)
            registry.addResourceHandler("/**")
                    .addResourceLocations("classpath:/static/")
                    .resourceChain(true);
        }
    }
}

