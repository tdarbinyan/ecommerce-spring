package com.mipt.fullstack.estore.config;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@RestController
@Configuration
@RequestMapping("/")
public class WebConfiguration implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(final CorsRegistry registry) {
        registry.addMapping("/**").allowedOrigins("http://localhost:3000");
    }

    @GetMapping("/")
    public ResponseEntity<String> getSomeThing() {
        // Your logic here
        return ResponseEntity.ok("[Some data]");
    }

    @GetMapping("/testing")
    public ResponseEntity<String> getAbdul() {
        return ResponseEntity.ok("[Some test data]");
    }


}