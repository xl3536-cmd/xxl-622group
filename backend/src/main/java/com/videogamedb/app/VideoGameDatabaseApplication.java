package com.videogamedb.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
@EnableMongoRepositories(basePackages = "com.videogamedb.app.repositories")
public class VideoGameDatabaseApplication {

    public static void main(String[] args) {
        SpringApplication.run(VideoGameDatabaseApplication.class, args);
    }
}