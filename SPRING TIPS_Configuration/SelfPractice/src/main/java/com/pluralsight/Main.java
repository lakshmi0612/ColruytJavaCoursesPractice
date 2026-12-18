package com.pluralsight;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;


public class Main {


    public static void main(String[] args) {

//        SpringApplication.run(AppConfig.class, args);
        new SpringApplicationBuilder().sources(AppConfig.class).run(args);

    }

}