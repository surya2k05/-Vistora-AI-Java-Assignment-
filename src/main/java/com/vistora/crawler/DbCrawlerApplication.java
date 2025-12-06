package com.vistora.crawler;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
public class DbCrawlerApplication {

	public static void main(String[] args) {
		SpringApplication.run(DbCrawlerApplication.class, args);
	}

}
