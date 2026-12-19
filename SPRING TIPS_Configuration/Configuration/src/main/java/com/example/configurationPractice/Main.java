package com.example.configurationPractice;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.context.annotation.Bean;

@Slf4j
@SpringBootApplication
@ConfigurationPropertiesScan
public class Main {

    public static void main(String[] args) {
        new SpringApplicationBuilder()
                .sources(Main.class)
                .initializers(context->
                        context.getEnvironment()
                                .getPropertySources()
                                .addLast(new AppConfigurationSource()))
                .run(args);


    }

    @Bean
    public ApplicationRunner runner(@Value("${app.owner}") String owner,
                                    @Value("${student.name}") String name){
        return new ApplicationRunner() {
            @Override
            public void run(ApplicationArguments args){
                log.info("My name is "+name);
                log.info("My wner is "+owner);

            }
        };
    }

    @Bean
    public ApplicationRunner runStudent(StudentProperties studentProperties){
        return args->{
            System.out.println(studentProperties.getName());
        };
    }
}
