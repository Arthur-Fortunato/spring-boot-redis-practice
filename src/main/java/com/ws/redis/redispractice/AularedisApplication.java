package com.ws.redis.redispractice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching //para o uso do redis
public class AularedisApplication {

	public static void main(String[] args) {
		SpringApplication.run(AularedisApplication.class, args);
	}

}
