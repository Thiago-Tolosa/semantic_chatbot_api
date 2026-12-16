package com.thiago.knnchatbotapi;

import com.thiago.knnchatbotapi.config.GeminiProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(GeminiProperties.class)
public class KnnChatbotApiApplication {

	static void main(String[] args) {
		SpringApplication.run(KnnChatbotApiApplication.class, args);
	}

}
