package com.example;

import org.springframework.boot.Banner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.boot.SpringApplication;

@RestController
@SpringBootApplication
public class MyApplication {
     @RequestMapping("/")
        String home() {
            return "Hello, Spring Boot!";
        }
    public static void main(String[] args) {

        SpringApplication app = new SpringApplication(MyApplication.class);
        app.setBannerMode(Banner.Mode.OFF);
        app.run(args);
       
    }
}