package com.example.configuration;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.context.properties.bind.ConstructorBinding;
import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.Environment;
import org.springframework.core.env.PropertySource;

@Slf4j
@EnableConfigurationProperties({BootifulProperties.class})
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

	@Autowired
	void contributeToPropertySources(ConfigurableEnvironment environment){
		environment.getPropertySources().addLast(new BootifulPropertySource());
	}

	@Bean
	ApplicationRunner applicationRunner(Environment environment,
										@Value("${spring.datasource.url}") String databaseCon,
										@Value("${USERPROFILE}") String userHome,
										@Value("${bootiful-message}") String bootifulMsg,
										@Value("${bootiful.messgae}") String bootiful,
										@Value("${greetings-message:Default Hello}") String defaultValue){
		return args -> {

			log.info("message from foo.properties "+ environment.getProperty("message-from-application-properties"));
			log.info("default value : " +defaultValue);
			log.info("User home "+userHome);
			log.info("DB : "+databaseCon);
			log.info(bootifulMsg);
			log.info(bootiful);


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

@Data
@RequiredArgsConstructor
@ConfigurationProperties("bootiful")
 class BootifulProperties{

	private final String message;


 }