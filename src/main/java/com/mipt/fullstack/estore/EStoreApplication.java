package com.mipt.fullstack.estore;

import com.mipt.fullstack.estore.data.Item;
import com.mipt.fullstack.estore.repository.ItemRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

@SpringBootApplication
public class EStoreApplication {

	public static void main(String[] args) {
		SpringApplication.run(EStoreApplication.class, args);
	}

	@Bean
	public WebMvcConfigurer corsConfigurer() {
		return new WebMvcConfigurer() {
			@Override
			public void addCorsMappings(CorsRegistry registry) {
				registry.addMapping("/user").allowedOrigins("http://localhost:3000");
			}
		};
	}

	/*Item item1 = new Item("10", "nike", 100, "img1", "male");
	Item item2 = new Item("12", "adidas", 200, "img2", "female");

	ItemRepository itemRepository;
	itemRepository.save(item1);*/

}
