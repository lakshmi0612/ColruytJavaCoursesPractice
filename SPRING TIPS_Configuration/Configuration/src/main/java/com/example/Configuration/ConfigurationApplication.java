package com.example.configuration;


import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.Environment;
import org.springframework.core.env.PropertySource;

@Slf4j
@SpringBootApplication
public class ConfigurationApplication {

	public static void main(String[] args) {

//		SpringApplication.run(ConfigurationApplication.class, args);

		new SpringApplicationBuilder()
				.sources(ConfigurationApplication.class)
				.initializers(new ApplicationContextInitializer<ConfigurableApplicationContext>() {
					@Override
					public void initialize(ConfigurableApplicationContext applicationContext) {

						var propertSources = applicationContext.getEnvironment().getPropertySources();
						propertSources.addLast(new BootifulPropertySource());
					}
				})
				.run(args);
	}

	@Bean
	ApplicationRunner applicationRunner(Environment environment,
										@Value("${spring.datasource.url}") String databaseCon,
										@Value("${USERPROFILE}") String userHome,
										@Value("${bootiful-message}") String bootifulMsg,
										@Value("${greetings-message:Default Hello}") String defaultValue){
		return args -> {

			log.info("message from foo.properties "+ environment.getProperty("message-from-application-properties"));
			log.info("default value : " +defaultValue);
			log.info("User home "+userHome);
			log.info("DB : "+databaseCon);
			log.info(bootifulMsg);


		};

	}
	static class BootifulPropertySource extends PropertySource<String>{

		public BootifulPropertySource(){
			super("bootiful");
		}

		@Override
		public Object getProperty(String name) {

			if(name.equalsIgnoreCase("bootiful-message")){
				return "Hello from " + BootifulPropertySource.class.getSimpleName()+"!";
			}
			return null;
		}
	}

}
 class BootifulProperties{

 }