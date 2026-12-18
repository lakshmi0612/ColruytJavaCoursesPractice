package com.pluralsight;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.Environment;

@SpringBootApplication
public class AppConfig {

    @Autowired
    ConfigurableEnvironment environment;


    private static final Logger log = LoggerFactory.getLogger(AppConfig.class);

    @Bean
    public ApplicationRunner applicationRunner(@Value("${app.name}") String appName,
                                               @Value("${app.owner:me}") String owner){
        return new ApplicationRunner() {
            @Override
            public void run(ApplicationArguments args){
                log.info("App name is : "+appName);
                log.info("Owner is "+owner);
                log.info("Year is: {}", environment.getProperty("app.year"));


            }
        };
    }
}
